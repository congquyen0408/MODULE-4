package com.example.doctormanagement.model.projection;

public interface TopDoctorProjection {
    Long getDoctorId();
    String getDoctorCode();
    String getFullName();
    String getSpecialization();
    Long getTotalRecords();
}
