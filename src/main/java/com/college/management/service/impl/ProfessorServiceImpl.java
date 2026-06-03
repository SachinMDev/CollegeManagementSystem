package com.college.management.service.impl;

import com.college.management.dto.ProfessorRequestDto;
import com.college.management.dto.ProfessorResponseDto;
import com.college.management.entity.Professor;
import com.college.management.entity.Student;
import com.college.management.entity.Subject;
import com.college.management.exception.ResourceNotFoundException;
import com.college.management.repository.ProfessorRepository;
import com.college.management.repository.StudentRepository;
import com.college.management.repository.SubjectRepository;
import com.college.management.service.ProfessorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ProfessorServiceImpl implements ProfessorService {

    private final ProfessorRepository professorRepository;
    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;

    @Override
    public ProfessorResponseDto createProfessor(ProfessorRequestDto dto) {
        Professor professor = new Professor();
        professor.setTitle(dto.getTitle());
        Professor saved = professorRepository.save(professor);
        return mapToResponse(saved);
    }

    @Override
    public ProfessorResponseDto getProfessorById(Long id) {
        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Professor not found with id: " + id));
        return mapToResponse(professor);
    }

    @Override
    public List<ProfessorResponseDto> getAllProfessors() {
        return professorRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void assignStudentToProfessor(Long professorId, Long studentId) {
        Professor professor = professorRepository.findById(professorId)
                .orElseThrow(() -> new ResourceNotFoundException("Professor not found"));
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        professor.addStudent(student);
        professorRepository.save(professor);
    }

    @Override
    public void assignSubjectToProfessor(Long professorId, Long subjectId) {
        Professor professor = professorRepository.findById(professorId)
                .orElseThrow(() -> new ResourceNotFoundException("Professor not found"));
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found"));
        professor.addSubject(subject);
        professorRepository.save(professor);
    }

    private ProfessorResponseDto mapToResponse(Professor professor) {
        ProfessorResponseDto dto = new ProfessorResponseDto();
        dto.setId(professor.getId());
        dto.setTitle(professor.getTitle());
        dto.setSubjectTitles(professor.getSubjects().stream()
                .map(Subject::getTitle)
                .collect(Collectors.toList()));
        dto.setStudentNames(professor.getStudents().stream()
                .map(Student::getName)
                .collect(Collectors.toList()));
        return dto;
    }
}