package com.college.management.service;

import com.college.management.dto.SubjectRequestDto;
import com.college.management.dto.SubjectResponseDto;
import java.util.List;

public interface SubjectService {
    SubjectResponseDto createSubject(SubjectRequestDto dto);
    SubjectResponseDto getSubjectById(Long id);
    List<SubjectResponseDto> getAllSubjects();
}