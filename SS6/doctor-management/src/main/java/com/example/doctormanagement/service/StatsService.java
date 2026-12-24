package com.example.doctormanagement.service;

import com.example.doctormanagement.model.enums.MedicalRecordStatus;
import com.example.doctormanagement.model.projection.FrequentPatientProjection;
import com.example.doctormanagement.model.projection.LatestPatientProjection;
import com.example.doctormanagement.model.projection.TopDoctorProjection;
import com.example.doctormanagement.repository.MedicalRecordRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StatsService {
    private final MedicalRecordRepository medicalRecordRepository;
    public StatsService(MedicalRecordRepository medicalRecordRepository) {
        this.medicalRecordRepository = medicalRecordRepository;
    }

    // Phuong thuc: Lay 10 ho so PROCESSING moi nhat
    public List<LatestPatientProjection> getLatestPatients() {
        return medicalRecordRepository.findLastestProcessingPatients(
                MedicalRecordStatus.PROCESSING,
                PageRequest.of(0, 10)
        );
    }

    // Phuong thuc: Lay Top 10 bac si cos nhieu ho so nhat
    public List<TopDoctorProjection> getTopDoctors() {
        return medicalRecordRepository.findTopDoctors();
    }

    // Phuong thuc: Lay Top 10 benh nhan co nhieu ho so nhat
    public List<FrequentPatientProjection> getFrequentPatients() {
        return medicalRecordRepository.findFrequentPatients();
    }
}
