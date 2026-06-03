package com.college.management.controller;

import com.college.management.dto.ProfessorRequestDto;
import com.college.management.dto.ProfessorResponseDto;
import com.college.management.service.ProfessorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/professors")
@RequiredArgsConstructor
public class ProfessorController {

    private final ProfessorService professorService;

    @PostMapping
    public ResponseEntity<ProfessorResponseDto> createProfessor(@RequestBody ProfessorRequestDto dto) {
        return new ResponseEntity<>(professorService.createProfessor(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfessorResponseDto> getProfessor(@PathVariable Long id) {
        return ResponseEntity.ok(professorService.getProfessorById(id));
    }

    @GetMapping
    public ResponseEntity<List<ProfessorResponseDto>> getAllProfessors() {
        return ResponseEntity.ok(professorService.getAllProfessors());
    }

    @PutMapping("/{professorId}/students/{studentId}")
    public ResponseEntity<Void> assignStudentToProfessor(@PathVariable Long professorId, @PathVariable Long studentId) {
        professorService.assignStudentToProfessor(professorId, studentId);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{professorId}/subjects/{subjectId}")
    public ResponseEntity<Void> assignSubjectToProfessor(@PathVariable Long professorId, @PathVariable Long subjectId) {
        professorService.assignSubjectToProfessor(professorId, subjectId);
        return ResponseEntity.ok().build();
    }
}