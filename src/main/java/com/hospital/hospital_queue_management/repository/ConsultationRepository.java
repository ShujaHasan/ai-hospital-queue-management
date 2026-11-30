package com.hospital.hospital_queue_management.repository;

import com.hospital.hospital_queue_management.model.Consultation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsultationRepository
        extends JpaRepository<Consultation, Integer> {
}