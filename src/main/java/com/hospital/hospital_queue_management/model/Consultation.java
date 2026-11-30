package com.hospital.hospital_queue_management.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "consultations")
public class Consultation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "consultation_id")
    private Integer consultationId;

    @OneToOne
    @JoinColumn(name = "visit_id", nullable = false, unique = true)
    private Visit visit;

    @ManyToOne
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    @Column(name = "consultation_notes", columnDefinition = "TEXT")
    private String consultationNotes;

    @Column(name = "consultation_date")
    private LocalDateTime consultationDate;

    private String status = "IN_PROGRESS";

    public Consultation() {}

    @PrePersist
    public void beforeSave() {
        if (consultationDate == null) {
            consultationDate = LocalDateTime.now();
        }
    }

    public Integer getConsultationId() { return consultationId; }
    public Visit getVisit() { return visit; }
    public Doctor getDoctor() { return doctor; }
    public String getConsultationNotes() { return consultationNotes; }
    public LocalDateTime getConsultationDate() { return consultationDate; }
    public String getStatus() { return status; }

    public void setVisit(Visit visit) { this.visit = visit; }
    public void setDoctor(Doctor doctor) { this.doctor = doctor; }
    public void setConsultationNotes(String notes) { this.consultationNotes = notes; }
    public void setStatus(String status) { this.status = status; }

    public void setConsultationDate(LocalDateTime consultationDate) {
        this.consultationDate = consultationDate;
    }

    
}
