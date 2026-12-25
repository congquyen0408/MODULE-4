package com.example.ss7.controller;

import com.example.ss7.dto.StudentDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class StudentController {

    // --- Thymeleaf Form ---
    @GetMapping("/students/new")
    public String showForm(Model model) {
        model.addAttribute("student", new StudentDTO());
        return "student-form";
    }

    @PostMapping("/students")
    public String submitForm(@Valid @ModelAttribute("student") StudentDTO student,
                             BindingResult bindingResult,
                             Model model) {
        if (bindingResult.hasErrors()) {
            return "student-form";
        }
        model.addAttribute("successMessage", "Thêm sinh viên thành công: " + student.getFullName());
        return "student-form";
    }

    // --- REST API v1 (Đúng yêu cầu bài 4) ---
    @PostMapping("/api/v1/students")
    @ResponseBody
    public ResponseEntity<?> createStudentV1(@Valid @RequestBody StudentDTO studentDTO,
                                             BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            List<FieldError> fieldErrors = bindingResult.getFieldErrors();

            for (int i = 0; i < fieldErrors.size(); i++) {
                FieldError error = fieldErrors.get(i);
                errors.put(error.getField(), error.getDefaultMessage());
            }
            return ResponseEntity.badRequest().body(errors);
        }

        return ResponseEntity.ok("Thêm sinh viên thành công");
    }

    // --- REST API cũ (giữ tương thích) ---
    @PostMapping("/api/students")
    @ResponseBody
    public ResponseEntity<?> createStudentApi(@Valid @RequestBody StudentDTO studentDTO,
                                              BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            List<FieldError> fieldErrors = bindingResult.getFieldErrors();

            for (int i = 0; i < fieldErrors.size(); i++) {
                FieldError error = fieldErrors.get(i);
                errors.put(error.getField(), error.getDefaultMessage());
            }
            return ResponseEntity.badRequest().body(errors);
        }

        return ResponseEntity.ok("Thêm sinh viên thành công: " + studentDTO.getFullName());
    }
}