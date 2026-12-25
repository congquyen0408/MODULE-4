package com.example.ss7.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class StudentDTO {

    @NotBlank(message = "Họ tên không được để trống")
    @Size(min = 5, max = 100, message = "Họ tên phải có độ dài từ 5 đến 100 ký tự")
    private String fullName;

    @NotBlank(message = "Chuyên ngành không được để trống")
    private String major;

    @Min(value = 18, message = "Tuổi sinh viên phải từ 18 trở lên")
    private Integer age;

    @Min(value = 0, message = "Điểm trung bình không được nhỏ hơn 0.0")
    @Max(value = 10, message = "Điểm trung bình không được lớn hơn 10.0")
    private Double gpa;

    public StudentDTO() {
    }

    public StudentDTO(String fullName, String major, Integer age, Double gpa) {
        this.fullName = fullName;
        this.major = major;
        this.age = age;
        this.gpa = gpa;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Double getGpa() {
        return gpa;
    }

    public void setGpa(Double gpa) {
        this.gpa = gpa;
    }
}