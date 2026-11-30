
package com.hospital.hospital_queue_management.repository;

import com.hospital.hospital_queue_management.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository
        extends JpaRepository<Department, Integer> {

}
