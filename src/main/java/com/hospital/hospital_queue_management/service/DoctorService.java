package com.hospital.hospital_queue_management.service;


import com.hospital.hospital_queue_management.dto.ConsultationForm;
import com.hospital.hospital_queue_management.model.*;
import com.hospital.hospital_queue_management.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final VisitRepository visitRepository;
    private final QueueEntryRepository queueEntryRepository;
    private final ConsultationRepository consultationRepository;

    public DoctorService(
            DoctorRepository doctorRepository,
            VisitRepository visitRepository,
            QueueEntryRepository queueEntryRepository,
            ConsultationRepository consultationRepository) {

        this.doctorRepository = doctorRepository;
        this.visitRepository = visitRepository;
        this.queueEntryRepository = queueEntryRepository;
        this.consultationRepository = consultationRepository;
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public Doctor getDoctorById(Integer doctorId) {
        return doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
    }

    public List<Doctor> getDoctorsByDepartment(Integer departmentId) {
        return doctorRepository.findByDepartmentDepartmentId(departmentId);
    }

    public List<Visit> getCalledPatients(Integer departmentId) {
        return visitRepository
                .findByDepartmentDepartmentIdAndStatusOrderByVisitDateAsc(
                        departmentId, "CALLED");
    }

    public List<Visit> getDoctorPatients(Integer doctorId) {
        return visitRepository
                .findByDoctorDoctorIdAndStatusOrderByVisitDateAsc(
                        doctorId, "IN_PROGRESS");
    }

    @Transactional
    public void startConsultation(Integer visitId, Integer doctorId) {

        Visit visit = visitRepository.findById(visitId)
                .orElseThrow(() -> new RuntimeException("Visit not found"));

        Doctor doctor = getDoctorById(doctorId);

        if (!visit.getStatus().equals("CALLED")) {
            throw new RuntimeException("This patient has not been called.");
        }

        if (!visit.getDepartment().getDepartmentId()
                .equals(doctor.getDepartment().getDepartmentId())) {
            throw new RuntimeException(
                    "Doctor and patient must belong to the same department.");
        }

        visit.setDoctor(doctor);
        visit.setStatus("IN_PROGRESS");

        visitRepository.save(visit);
    }

    @Transactional
    public void completeConsultation(ConsultationForm form) {

        Visit visit = visitRepository.findById(form.getVisitId())
                .orElseThrow(() -> new RuntimeException("Visit not found"));

        Doctor doctor = getDoctorById(form.getDoctorId());

        if (!"IN_PROGRESS".equals(visit.getStatus())
                || visit.getDoctor() == null
                || !visit.getDoctor().getDoctorId().equals(doctor.getDoctorId())) {
            throw new RuntimeException(
                    "This visit is not assigned to this doctor.");
        }

        Consultation consultation = new Consultation();
        consultation.setVisit(visit);
        consultation.setDoctor(doctor);
        consultation.setConsultationNotes(form.getConsultationNotes());
        consultation.setConsultationDate(LocalDateTime.now());
        consultation.setStatus("COMPLETED");

        consultationRepository.save(consultation);

        visit.setStatus("COMPLETED");
        visitRepository.save(visit);

        QueueEntry queueEntry = queueEntryRepository
                .findByVisitVisitId(visit.getVisitId())
                .orElseThrow(() -> new RuntimeException("Queue entry not found"));

        queueEntry.setQueueStatus("COMPLETED");
        queueEntryRepository.save(queueEntry);
    }
}