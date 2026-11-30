package com.hospital.hospital_queue_management.controller;


import com.hospital.hospital_queue_management.dto.VisitForm;
import com.hospital.hospital_queue_management.model.Department;
import com.hospital.hospital_queue_management.model.Patient;
import com.hospital.hospital_queue_management.model.QueueEntry;
import com.hospital.hospital_queue_management.repository.DepartmentRepository;
import com.hospital.hospital_queue_management.repository.PatientRepository;
import com.hospital.hospital_queue_management.service.VisitService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class VisitController {

    private final VisitService visitService;
    private final PatientRepository patientRepository;
    private final DepartmentRepository departmentRepository;

    public VisitController(
            VisitService visitService,
            PatientRepository patientRepository,
            DepartmentRepository departmentRepository) {

        this.visitService = visitService;
        this.patientRepository = patientRepository;
        this.departmentRepository = departmentRepository;
    }

    @GetMapping("/visits/new")
    public String showVisitForm(Model model) {

        model.addAttribute("visitForm", new VisitForm());
        model.addAttribute("patients", patientRepository.findAll());
        model.addAttribute("departments", departmentRepository.findAll());

        return "visit-registration";
    }

    @PostMapping("/visits/save")
    public String saveVisit(
            @Valid @ModelAttribute("visitForm") VisitForm form,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("patients", patientRepository.findAll());
            model.addAttribute("departments", departmentRepository.findAll());
            return "visit-registration";
        }

        try {
            QueueEntry entry = visitService.registerVisit(form);

            return "redirect:/queue/token/" + entry.getQueueId();

        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("patients", patientRepository.findAll());
            model.addAttribute("departments", departmentRepository.findAll());

            return "visit-registration";
        }
    }

    @GetMapping("/queue/token/{id}")
    public String showToken(@PathVariable Integer id, Model model) {

        QueueEntry entry = visitService.getQueueEntry(id);
        model.addAttribute("entry", entry);

        return "queue-token";
    }

    @GetMapping("/queue")
    public String showQueue(
            @RequestParam(required = false) Integer departmentId,
            Model model) {

        model.addAttribute("departments", departmentRepository.findAll());
        model.addAttribute("selectedDepartmentId", departmentId);

        if (departmentId != null) {
            model.addAttribute("queue",
                    visitService.getWaitingQueue(departmentId));
        }

        return "queue";
    }

    @PostMapping("/queue/call-next")
    public String callNextPatient(@RequestParam Integer departmentId) {

        try {
            visitService.callNextPatient(departmentId);
        } catch (RuntimeException ignored) {
            // The queue page will display the updated queue.
        }

        return "redirect:/queue?departmentId=" + departmentId;
    }
}