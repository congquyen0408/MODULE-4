package com.example.doctormanagement.controller;

import com.example.doctormanagement.model.entity.Doctor;
import com.example.doctormanagement.service.DoctorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {
    private final DoctorService doctorService;
    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    // API them bac si
    @PostMapping
    public Doctor addDoctor(@RequestBody Doctor doctor) {
        return doctorService.addDoctor(doctor);
    }

    // API xoa bac si
    @DeleteMapping("/{id}")
    public String delateDoctor(@PathVariable Long id) {
        doctorService.deleteDoctorById(id);
        return "Doctor deleted successfully!";
    }

    // API cap nhat bac si
    @PutMapping("/{id}")
    public Doctor updateDoctor(@PathVariable Long id, @RequestBody Doctor doctor) {
        return doctorService.updateDoctor(id, doctor);
    }

    // API lay danh sach bac si
    @GetMapping
    public List<Doctor> getAllDoctors() {
        return doctorService.getAllDoctors();
    }
}
