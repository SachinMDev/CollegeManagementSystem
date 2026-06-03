package com.college.management.controller;

import com.college.management.dto.StudentRequestDto;
import com.college.management.dto.StudentResponseDto;
import com.college.management.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<StudentResponseDto> createStudent(@RequestBody StudentRequestDto dto) {
        return new ResponseEntity<>(studentService.createStudent(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDto> getStudent(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @GetMapping
    public ResponseEntity<List<StudentResponseDto>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @PutMapping("/{studentId}/subjects/{subjectId}")
    public ResponseEntity<Void> assignSubjectToStudent(@PathVariable Long studentId, @PathVariable Long subjectId) {
        studentService.assignSubjectToStudent(studentId, subjectId);
        return ResponseEntity.ok().build();
    }
}