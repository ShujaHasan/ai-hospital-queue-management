package com.hospital.hospital_queue_management.repository;

import com.hospital.hospital_queue_management.model.AIRecommendation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AIRecommendationRepository
        extends JpaRepository<AIRecommendation, Integer> {
}
