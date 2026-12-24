package com.example.doctormanagement.model.projection;

import java.time.LocalDateTime;

public interface LatestPatientProjection {
    Long getPatientId();
    String getPatientCode();
    String getFullName();
    String getDiagnosis();
    LocalDateTime getCreatedAt();
}
