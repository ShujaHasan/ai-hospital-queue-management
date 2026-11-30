package com.hospital.hospital_queue_management.repository;


import com.hospital.hospital_queue_management.model.Visit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VisitRepository extends JpaRepository<Visit, Integer> {
    List<Visit> findByDepartmentDepartmentIdAndStatusOrderByVisitDateAsc(
            Integer departmentId, String status);

    List<Visit> findByDoctorDoctorIdAndStatusOrderByVisitDateAsc(
            Integer doctorId, String status);
}