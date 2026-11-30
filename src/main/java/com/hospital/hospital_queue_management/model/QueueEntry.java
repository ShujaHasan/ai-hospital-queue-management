package com.hospital.hospital_queue_management.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "queue_entries",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"department_id", "queue_date", "token_number"}
        )
)
public class QueueEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "queue_id")
    private Integer queueId;

    @ManyToOne
    @JoinColumn(name = "visit_id", nullable = false)
    private Visit visit;

    @ManyToOne
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    @Column(name = "token_number", nullable = false)
    private Integer tokenNumber;

    @Column(name = "queue_date")
    private LocalDate queueDate;

    @Column(name = "priority_level")
    private Integer priorityLevel = 0;

    @Column(name = "queue_status")
    private String queueStatus = "WAITING";

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public QueueEntry() {}

    @PrePersist
    public void beforeSave() {
        if (queueDate == null) queueDate = LocalDate.now();
        if (createdAt == null) createdAt = LocalDateTime.now();
    }

    public Integer getQueueId() { return queueId; }
    public Visit getVisit() { return visit; }
    public Department getDepartment() { return department; }
    public Integer getTokenNumber() { return tokenNumber; }
    public LocalDate getQueueDate() { return queueDate; }
    public Integer getPriorityLevel() { return priorityLevel; }
    public String getQueueStatus() { return queueStatus; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setVisit(Visit visit) { this.visit = visit; }
    public void setDepartment(Department department) { this.department = department; }
    public void setTokenNumber(Integer tokenNumber) { this.tokenNumber = tokenNumber; }
    public void setPriorityLevel(Integer priorityLevel) { this.priorityLevel = priorityLevel; }
    public void setQueueStatus(String queueStatus) { this.queueStatus = queueStatus; }

    public void setQueueDate(LocalDate queueDate) {
        this.queueDate = queueDate;
    }



}
