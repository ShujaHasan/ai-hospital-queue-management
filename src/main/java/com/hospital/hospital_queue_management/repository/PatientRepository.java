package com.hospital.hospital_queue_management.repository;



import com.hospital.hospital_queue_management.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository
        extends JpaRepository<Patient, Integer> {

}
