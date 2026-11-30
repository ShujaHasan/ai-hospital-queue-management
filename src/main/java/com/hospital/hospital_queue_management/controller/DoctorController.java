package com.hospital.hospital_queue_management.controller;

import com.hospital.hospital_queue_management.dto.ConsultationForm;
import com.hospital.hospital_queue_management.model.Doctor;
import com.hospital.hospital_queue_management.model.Visit;
import com.hospital.hospital_queue_management.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping("/doctors")
    public String showDoctors(Model model) {
        model.addAttribute("doctors", doctorService.getAllDoctors());
        return "doctors";
    }

    @GetMapping("/doctor/dashboard")
    public String showDashboard(
            @RequestParam(required = false) Integer doctorId,
            Model model) {

        model.addAttribute("doctors", doctorService.getAllDoctors());
        model.addAttribute("selectedDoctorId", doctorId);

        if (doctorId != null) {
            Doctor doctor = doctorService.getDoctorById(doctorId);

            model.addAttribute("doctor", doctor);
            model.addAttribute("calledPatients",
                    doctorService.getCalledPatients(
                            doctor.getDepartment().getDepartmentId()));
            model.addAttribute("activePatients",
                    doctorService.getDoctorPatients(doctorId));
        }

        return "doctor-dashboard";
    }

    @PostMapping("/doctor/start")
    public String startConsultation(
            @RequestParam Integer visitId,
            @RequestParam Integer doctorId) {

        try {
            doctorService.startConsultation(visitId, doctorId);
        } catch (RuntimeException e) {
            return "redirect:/doctor/dashboard?doctorId=" + doctorId
                    + "&error=" + e.getMessage();
        }

        return "redirect:/doctor/dashboard?doctorId=" + doctorId;
    }

    @GetMapping("/doctor/consultation/{visitId}")
    public String showConsultationForm(
            @PathVariable Integer visitId,
            @RequestParam Integer doctorId,
            Model model) {

        ConsultationForm form = new ConsultationForm();
        form.setVisitId(visitId);
        form.setDoctorId(doctorId);

        model.addAttribute("consultationForm", form);
        model.addAttribute("doctor",
                doctorService.getDoctorById(doctorId));

        return "consultation";
    }

    @PostMapping("/doctor/consultation/complete")
    public String completeConsultation(
            @Valid @ModelAttribute("consultationForm")
            ConsultationForm form,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("doctor",
                    doctorService.getDoctorById(form.getDoctorId()));

            return "consultation";
        }

        try {
            doctorService.completeConsultation(form);
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("doctor",
                    doctorService.getDoctorById(form.getDoctorId()));

            return "consultation";
        }

        return "redirect:/doctor/dashboard?doctorId="
                + form.getDoctorId();
    }
}