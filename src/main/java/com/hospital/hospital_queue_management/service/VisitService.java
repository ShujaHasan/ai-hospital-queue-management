package com.hospital.hospital_queue_management.service;

import com.hospital.hospital_queue_management.dto.VisitForm;
import com.hospital.hospital_queue_management.model.*;
import com.hospital.hospital_queue_management.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class VisitService {

    private final VisitRepository visitRepository;
    private final PatientRepository patientRepository;
    private final DepartmentRepository departmentRepository;
    private final QueueEntryRepository queueEntryRepository;

    public VisitService(
            VisitRepository visitRepository,
            PatientRepository patientRepository,
            DepartmentRepository departmentRepository,
            QueueEntryRepository queueEntryRepository) {

        this.visitRepository = visitRepository;
        this.patientRepository = patientRepository;
        this.departmentRepository = departmentRepository;
        this.queueEntryRepository = queueEntryRepository;
    }

    @Transactional
    public QueueEntry registerVisit(VisitForm form) {

        Patient patient = patientRepository.findById(form.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Department department = departmentRepository.findById(form.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));

        Visit visit = new Visit();
        visit.setPatient(patient);
        visit.setDepartment(department);
        visit.setSymptoms(form.getSymptoms());
        visit.setVisitDate(LocalDateTime.now());
        visit.setStatus("WAITING");

        visit = visitRepository.save(visit);

        LocalDate today = LocalDate.now();

        int nextToken = queueEntryRepository
                .findTopByDepartmentDepartmentIdAndQueueDateOrderByTokenNumberDesc(
                        department.getDepartmentId(), today)
                .map(entry -> entry.getTokenNumber() + 1)
                .orElse(1);

        QueueEntry entry = new QueueEntry();
        entry.setVisit(visit);
        entry.setDepartment(department);
        entry.setTokenNumber(nextToken);
        entry.setQueueDate(today);
        entry.setPriorityLevel(0);
        entry.setQueueStatus("WAITING");

        return queueEntryRepository.save(entry);
    }

    public List<QueueEntry> getWaitingQueue(Integer departmentId) {

        return queueEntryRepository
                .findByDepartmentDepartmentIdAndQueueDateAndQueueStatusOrderByTokenNumberAsc(
                        departmentId, LocalDate.now(), "WAITING");
    }

    @Transactional
    public QueueEntry callNextPatient(Integer departmentId) {

        List<QueueEntry> waiting = getWaitingQueue(departmentId);

        if (waiting.isEmpty()) {
            throw new RuntimeException("No patients are waiting in this queue.");
        }

        QueueEntry next = waiting.get(0);
        next.setQueueStatus("CALLED");
        next.getVisit().setStatus("CALLED");

        return queueEntryRepository.save(next);
    }

    public QueueEntry getQueueEntry(Integer id) {
        return queueEntryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Queue entry not found"));
    }


}
