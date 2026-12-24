package com.example.doctormanagement.controller;

import com.example.doctormanagement.model.projection.FrequentPatientProjection;
import com.example.doctormanagement.model.projection.LatestPatientProjection;
import com.example.doctormanagement.model.projection.TopDoctorProjection;
import com.example.doctormanagement.service.StatsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/stats")
public class StatsController {
    private StatsService statsService;
    public StatsController(StatsService statsService) {
        this.statsService = statsService;
    }

    // API top 10 ho so processing moi nhat
    @GetMapping("/latest-patients")
    public List<LatestPatientProjection> getLatestPatients() {
        return statsService.getLatestPatients();
    }

    // API top 10 bac si co nhieu ho so nhat
    @GetMapping("/top-doctors")
    public List<TopDoctorProjection> getTopDoctors() {
        return statsService.getTopDoctors();
    }

    // API top 10 benh nhan co nhieu ho so nhat
    @GetMapping("/frequent-patients")
    public List<FrequentPatientProjection> getFrequentPatients() {
        return statsService.getFrequentPatients();
    }
}
