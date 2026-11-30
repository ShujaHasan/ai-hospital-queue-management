package com.hospital.hospital_queue_management.repository;

import com.hospital.hospital_queue_management.model.QueueEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface QueueEntryRepository extends JpaRepository<QueueEntry, Integer> {
    List<QueueEntry> findByDepartmentDepartmentIdAndQueueDateAndQueueStatusOrderByTokenNumberAsc(
            Integer departmentId, LocalDate queueDate, String queueStatus);

    Optional<QueueEntry> findTopByDepartmentDepartmentIdAndQueueDateOrderByTokenNumberDesc(
            Integer departmentId, LocalDate queueDate);

    Optional<QueueEntry> findByVisitVisitId(Integer visitId);
}