package com.example.doctormanagement.service;

import com.example.doctormanagement.model.entity.Doctor;
import com.example.doctormanagement.repository.DoctorRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {
    private final DoctorRepository doctorRepository;
    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    // Them bac si

    public Doctor addDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    // Xoa bac si theo ID
    public void deleteDoctorById(Long id) {
        doctorRepository.deleteById(id);
    }

    // Cap nhat thong tin bac si
    @Transactional
    public Doctor updateDoctor(Long id, Doctor doctor) {
        Doctor existingDoctor = doctorRepository.findById(id).orElseThrow(() -> new RuntimeException("Doctor not found"));

        existingDoctor.setDoctorCode(doctor.getDoctorCode());
        existingDoctor.setFullName(doctor.getFullName());
        existingDoctor.setSpecialization(doctor.getSpecialization());
        existingDoctor.setExperienceYears(doctor.getExperienceYears());

        return existingDoctor;
    }

    // Lay danh sach bac si, sap xep theo ten tang dan
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll(
                Sort.by(Sort.Direction.ASC, "fullName")
        );
    }
}
