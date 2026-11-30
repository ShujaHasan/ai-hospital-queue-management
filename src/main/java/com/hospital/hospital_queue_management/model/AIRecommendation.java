package com.hospital.hospital_queue_management.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
    
@Entity
@Table(name = "ai_recommendations")
public class AIRecommendation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "recommendation_id")
    private Integer recommendationId;

    @ManyToOne
    @JoinColumn(name = "visit_id", nullable = false)
    private Visit visit;

    @ManyToOne
    @JoinColumn(name = "suggested_department_id", nullable = false)
    private Department suggestedDepartment;

    @Column(columnDefinition = "TEXT")
    private String explanation;

    @Column(name = "urgency_flag")
    private String urgencyFlag;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public AIRecommendation() {}

    @PrePersist
    public void beforeSave() {
        if (createdAt == null) createdAt = LocalDateTime.now();
    }

    public Integer getRecommendationId() { return recommendationId; }
    public Visit getVisit() { return visit; }
    public Department getSuggestedDepartment() { return suggestedDepartment; }
    public String getExplanation() { return explanation; }
    public String getUrgencyFlag() { return urgencyFlag; }

    public void setVisit(Visit visit) { this.visit = visit; }
    public void setSuggestedDepartment(Department department) { this.suggestedDepartment = department; }
    public void setExplanation(String explanation) { this.explanation = explanation; }
    public void setUrgencyFlag(String urgencyFlag) { this.urgencyFlag = urgencyFlag; }
}
