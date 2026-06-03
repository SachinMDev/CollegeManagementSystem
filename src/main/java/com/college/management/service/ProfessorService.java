package com.college.management.service;

import com.college.management.dto.ProfessorRequestDto;
import com.college.management.dto.ProfessorResponseDto;

import java.util.List;

public interface ProfessorService {
    ProfessorResponseDto createProfessor(ProfessorRequestDto dto);
    ProfessorResponseDto getProfessorById(Long id);
    List<ProfessorResponseDto> getAllProfessors();
    void assignStudentToProfessor(Long professorId, Long studentId);
    void assignSubjectToProfessor(Long professorId, Long subjectId);
}