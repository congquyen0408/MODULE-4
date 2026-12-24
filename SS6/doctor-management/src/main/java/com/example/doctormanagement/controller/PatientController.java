package com.example.doctormanagement.controller;

import com.example.doctormanagement.model.dto.PaginationResponse;
import com.example.doctormanagement.model.entity.Patient;
import com.example.doctormanagement.service.PatientService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/patients")
public class PatientController {
    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    // API them benh nhan
    @PostMapping
    public Patient addPatient(@RequestBody Patient patient) {
        return patientService.addPatient(patient);
    }

    // API xoa benh nhan
    @DeleteMapping("/{id}")
    public String deletePatient(@PathVariable Long id) {
        patientService.deletePatient(id);
        return "Patient deleted successfully";
    }

    // API tim kiem benh nhan theo ten va phan trang
    @GetMapping("/search")
    public PaginationResponse searchPatients(
            @RequestParam String patientName,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        Page<Patient> patientPage = patientService.searchPatients(
                patientName, page, size
        );

        return new PaginationResponse(
                patientPage.getContent(),
                patientPage.getTotalPages(),
                patientPage.getTotalElements(),
                patientPage.getNumber()
        );
    }
}
