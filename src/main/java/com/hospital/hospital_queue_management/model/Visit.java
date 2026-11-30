package com.hospital.hospital_queue_management.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "visits")
public class Visit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "visit_id")
    private Integer visitId;

    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    @Column(columnDefinition = "TEXT")
    private String symptoms;

    @Column(name = "visit_date")
    private LocalDateTime visitDate;

    private String status = "WAITING";

    public Visit() {}

    @PrePersist
    public void beforeSave() {
        if (visitDate == null) {
            visitDate = LocalDateTime.now();
        }
    }

    public Integer getVisitId() { return visitId; }
    public Patient getPatient() { return patient; }
    public Department getDepartment() { return department; }
    public Doctor getDoctor() { return doctor; }
    public String getSymptoms() { return symptoms; }
    public LocalDateTime getVisitDate() { return visitDate; }
    public String getStatus() { return status; }

    public void setPatient(Patient patient) { this.patient = patient; }
    public void setDepartment(Department department) { this.department = department; }
    public void setDoctor(Doctor doctor) { this.doctor = doctor; }
    public void setSymptoms(String symptoms) { this.symptoms = symptoms; }
    public void setStatus(String status) { this.status = status; }
    public void setVisitDate(LocalDateTime visitDate) {
        this.visitDate = visitDate;
    }



}
