package com.college.management.service.impl;

import com.college.management.dto.StudentRequestDto;
import com.college.management.dto.StudentResponseDto;
import com.college.management.entity.Professor;
import com.college.management.entity.Student;
import com.college.management.entity.Subject;
import com.college.management.exception.ResourceNotFoundException;
import com.college.management.repository.StudentRepository;
import com.college.management.repository.SubjectRepository;
import com.college.management.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;

    @Override
    public StudentResponseDto createStudent(StudentRequestDto dto) {
        Student student = new Student();
        student.setName(dto.getName());
        Student saved = studentRepository.save(student);
        return mapToResponse(saved);
    }

    @Override
    public StudentResponseDto getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        return mapToResponse(student);
    }

    @Override
    public List<StudentResponseDto> getAllStudents() {
        return studentRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void assignSubjectToStudent(Long studentId, Long subjectId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found"));
        student.addSubject(subject);
        studentRepository.save(student);
    }

    private StudentResponseDto mapToResponse(Student student) {
        StudentResponseDto dto = new StudentResponseDto();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setProfessorTitles(student.getProfessors().stream()
                .map(Professor::getTitle)
                .collect(Collectors.toList()));
        dto.setSubjectTitles(student.getSubjects().stream()
                .map(Subject::getTitle)
                .collect(Collectors.toList()));
        return dto;
    }
}