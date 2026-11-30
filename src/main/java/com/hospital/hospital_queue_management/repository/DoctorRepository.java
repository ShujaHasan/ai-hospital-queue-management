package com.hospital.hospital_queue_management.repository;

import com.hospital.hospital_queue_management.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DoctorRepository extends JpaRepository<Doctor, Integer> {
    List<Doctor> findByDepartmentDepartmentId(Integer departmentId);
}