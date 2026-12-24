package com.example.doctormanagement.model.projection;

public interface FrequentPatientProjection {
    Long getPatientId();
    String getPatientCode();
    String getFullName();
    Long getTotalRecords();
}
