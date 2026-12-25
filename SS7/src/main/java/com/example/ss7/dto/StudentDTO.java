package com.example.ss7.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class StudentDTO {

    // Bài 3: Bắt đầu bằng "SV" + 4 chữ số (VD: SV0001, SV9999)
    @NotBlank(message = "Mã sinh viên không được để trống")
    @Pattern(regexp = "^SV\\d{4}$", message = "Mã sinh viên phải có định dạng SVxxxx (VD: SV0001)")
    private String studentCode;

    // Bài 1: Không được để trống, độ dài 5 - 100 ký tự
    @NotBlank(message = "Họ tên không được để trống")
    @Size(min = 5, max = 100, message = "Họ tên phải có độ dài từ 5 đến 100 ký tự")
    private String fullName;

    // Bài 1: Chuyên ngành không được để trống
    @NotBlank(message = "Chuyên ngành không được để trống")
    private String major;

    // Bài 2: Tuổi sinh viên đại học >= 18
    @Min(value = 18, message = "Tuổi sinh viên phải từ 18 trở lên")
    private Integer age;

    // Bài 2: Điểm trung bình thang 10 (0.0 - 10.0)
    @Min(value = 0, message = "Điểm trung bình không được nhỏ hơn 0.0")
    @Max(value = 10, message = "Điểm trung bình không được lớn hơn 10.0")
    private Double gpa;

    public StudentDTO() {
    }

    public StudentDTO(String studentCode, String fullName, String major, Integer age, Double gpa) {
        this.studentCode = studentCode;
        this.fullName = fullName;
        this.major = major;
        this.age = age;
        this.gpa = gpa;
    }

    public String getStudentCode() {
        return studentCode;
    }

    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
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