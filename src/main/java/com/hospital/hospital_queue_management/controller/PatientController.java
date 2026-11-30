package com.hospital.hospital_queue_management.controller;


import com.hospital.hospital_queue_management.model.Patient;
import com.hospital.hospital_queue_management.service.PatientService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping("/new")
    public String showRegistrationForm(Model model) {
        model.addAttribute("patient", new Patient());
        return "registration";
    }

    @PostMapping("/save")
    public String registerPatient(@ModelAttribute Patient patient) {

        Patient savedPatient = patientService.registerPatient(patient);

        return "redirect:/patients/" + savedPatient.getPatientId();
    }

    @GetMapping("/{id}")
    public String showPatient(@PathVariable Integer id, Model model) {

        model.addAttribute("patient", patientService.getPatientById(id));

        return "patient-details";
    }

    @GetMapping
    public String listPatients(Model model) {
        model.addAttribute("patients", patientService.getAllPatients());

        return "patients";
    }
}

