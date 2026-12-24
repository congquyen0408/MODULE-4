package com.example.doctormanagement.repository;

import com.example.doctormanagement.model.entity.MedicalRecord;
import com.example.doctormanagement.model.enums.MedicalRecordStatus;
import com.example.doctormanagement.model.projection.FrequentPatientProjection;
import com.example.doctormanagement.model.projection.LatestPatientProjection;
import com.example.doctormanagement.model.projection.TopDoctorProjection;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long> {
    boolean existsByPatient_IdAndStatus(Long patient_id, MedicalRecordStatus status);

    // Truy van 10 ho so moi nhat
    @Query("""
           SELECT
                p.id AS patientId,
                p.patientCode AS patientCode,
                p.fullName AS fullName,
                mr.diagnosis AS diagnosis,
                mr.createdAt AS createdAt
           FROM MedicalRecord mr
           JOIN mr.patient p 
           WHERE mr.status = :status
           ORDER BY mr.createdAt DESC
           """)
    List<LatestPatientProjection> findLastestProcessingPatients(
            @Param("status") MedicalRecordStatus status,
            Pageable pageable
    );

    // Truy van 10 bac si gioi nhat
    @Query(value = """
            SELECT
                d.id AS doctorId,
                d.doctor_code AS doctorCode,
                d.full_name AS fullName,
                d.specialization AS specialization,
                COUNT(mr.id) AS totalRecords
            FROM medical_record mr
            JOIN doctor d ON mr.doctor_id = d.id
            GROUP BY d.id, d.doctor_code, d.full_name, d.specialization
            ORDER BY totalRecords DESC 
            LIMIT 10
            """, nativeQuery = true)
    List<TopDoctorProjection> findTopDoctors();

    // Truy van Top 10 benh nhan tai kham
    @Query(value = """
            SELECT 
                p.id AS patientId,
                p.patient_code AS patientCode,
                p.full_name AS fullName,
                COUNT(mr.id) AS totalRecords
            FROM medical_record mr
            JOIN patient p ON mr.patient_id = p.id
            GROUP BY p.id, p.patient_code, p.full_name
            ORDER BY totalRecords DESC 
            LIMIT 10
            """, nativeQuery = true)
    List<FrequentPatientProjection> findFrequentPatients();
}
