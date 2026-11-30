package com.hospital.hospital_queue_management.model;

import jakarta.persistence.*;

@Entity
@Table(name = "doctors")
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "doctor_id")
    private Integer doctorId;

    @Column(name = "doctor_name", nullable = false)
    private String doctorName;

    @ManyToOne
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    @Column(name = "availability_status")
    private String availabilityStatus = "AVAILABLE";

    public Doctor() {}

    public Integer getDoctorId() { return doctorId; }
    public String getDoctorName() { return doctorName; }
    public Department getDepartment() { return department; }
    public String getAvailabilityStatus() { return availabilityStatus; }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public void setAvailabilityStatus(String availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }
}
