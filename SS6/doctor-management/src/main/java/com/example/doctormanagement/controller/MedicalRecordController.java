package com.example.doctormanagement.controller;

import com.example.doctormanagement.model.dto.MedicalRecordRequest;
import com.example.doctormanagement.model.entity.MedicalRecord;
import com.example.doctormanagement.service.MedicalRecordService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/medical-records")
public class MedicalRecordController {
    private final MedicalRecordService medicalRecordService;

    public MedicalRecordController(MedicalRecordService medicalRecordService) {
        this.medicalRecordService = medicalRecordService;
    }

    // API tao ho so benh an moi
    @PostMapping
    public MedicalRecord createMedicalRecord(
            @RequestBody MedicalRecordRequest request
            ) {
        return medicalRecordService.createMedicalRecord(request);
    }
}
