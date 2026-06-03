package com.college.management.service;

import com.college.management.dto.StudentRequestDto;
import com.college.management.dto.StudentResponseDto;
import java.util.List;

public interface StudentService {
    StudentResponseDto createStudent(StudentRequestDto dto);
    StudentResponseDto getStudentById(Long id);
    List<StudentResponseDto> getAllStudents();
    void assignSubjectToStudent(Long studentId, Long subjectId);
}