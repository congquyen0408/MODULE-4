package com.example.doctormanagement.service;

import com.example.doctormanagement.model.dto.MedicalRecordRequest;
import com.example.doctormanagement.model.entity.Doctor;
import com.example.doctormanagement.model.entity.MedicalRecord;
import com.example.doctormanagement.model.entity.Patient;
import com.example.doctormanagement.model.enums.MedicalRecordStatus;
import com.example.doctormanagement.repository.DoctorRepository;
import com.example.doctormanagement.repository.MedicalRecordRepository;
import com.example.doctormanagement.repository.PatientRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.stereotype.Service;

@Service
public class MedicalRecordService{
    private final MedicalRecordRepository medicalRecordRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    public MedicalRecordService(
            MedicalRecordRepository medicalRecordRepository,
            PatientRepository patientRepository,
            DoctorRepository doctorRepository
    ) {
        this.medicalRecordRepository = medicalRecordRepository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
    }

    public MedicalRecord createMedicalRecord(MedicalRecordRequest request) {
        // Tim bac si
        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor Not Found"));

        // Tim benh nhanh
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient Not Found"));

        // Kiem tra benh nha co ho so dang PROCESSING khong
        boolean hasProcessingRecord =
                medicalRecordRepository.existsByPatient_IdAndStatus(
                        request.getPatientId(),
                        MedicalRecordStatus.PROCESSING
                );
        if (hasProcessingRecord) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Medical Record Already Exists"
            );
        }
        // Tao ho so benh an moi
        MedicalRecord medicalRecord = new MedicalRecord();
        medicalRecord.setDoctor(doctor);
        medicalRecord.setPatient(patient);
        medicalRecord.setDiagnosis(request.getDiagnosis());

        return medicalRecordRepository.save(medicalRecord);
    }
}
