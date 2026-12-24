package com.example.doctormanagement.service;

import com.example.doctormanagement.model.entity.Patient;
import com.example.doctormanagement.repository.PatientRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class PatientService {
    public final PatientRepository patientRepository;
    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    // Them benh nhan
    public Patient addPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    // Xoa benh nhan
    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }

    // Tim kiem benh nhan voi thong tin phan trang
    public Page<Patient> findAllAndSearch(Pageable pageable, String patientName) {
        return patientRepository.findByFullNameContaining(patientName, pageable);
    }

    // Tim kiem benh nhan theo ten va phan trang
    public Page<Patient> searchPatients(String patientName, int page, int size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(Sort.Direction.ASC, "fullName")
        );

        return findAllAndSearch(pageable, patientName);
    }
}
