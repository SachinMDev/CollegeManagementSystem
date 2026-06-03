package com.college.management.service.impl;

import com.college.management.dto.SubjectRequestDto;
import com.college.management.dto.SubjectResponseDto;
import com.college.management.entity.Subject;
import com.college.management.exception.ResourceNotFoundException;
import com.college.management.repository.SubjectRepository;
import com.college.management.service.SubjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SubjectServiceImpl implements SubjectService {

    private final SubjectRepository subjectRepository;

    @Override
    @Transactional
    public SubjectResponseDto createSubject(SubjectRequestDto dto) {
        Subject subject = new Subject();
        subject.setTitle(dto.getTitle());
        Subject saved = subjectRepository.save(subject);
        return mapToResponse(saved);
    }

    @Override
    public SubjectResponseDto getSubjectById(Long id) {
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with id: " + id));
        return mapToResponse(subject);
    }

    @Override
    public List<SubjectResponseDto> getAllSubjects() {
        return subjectRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private SubjectResponseDto mapToResponse(Subject subject) {
        SubjectResponseDto dto = new SubjectResponseDto();
        dto.setId(subject.getId());
        dto.setTitle(subject.getTitle());
        if (subject.getProfessor() != null) {
            dto.setProfessorTitle(subject.getProfessor().getTitle());
            dto.setProfessorId(subject.getProfessor().getId());
        }
        dto.setNumberOfStudents(subject.getStudents().size());
        return dto;
    }
}