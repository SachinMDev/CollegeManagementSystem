package com.college.management.controller;

import com.college.management.dto.AdmissionRecordRequestDto;
import com.college.management.dto.AdmissionRecordResponseDto;
import com.college.management.service.AdmissionRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admission-records")
@RequiredArgsConstructor
public class AdmissionRecordController {

    private final AdmissionRecordService admissionRecordService;

    @PostMapping
    public ResponseEntity<AdmissionRecordResponseDto> createRecord(@RequestBody AdmissionRecordRequestDto dto) {
        return new ResponseEntity<>(admissionRecordService.createRecord(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdmissionRecordResponseDto> getRecord(@PathVariable Long id) {
        return ResponseEntity.ok(admissionRecordService.getRecordById(id));
    }

    @GetMapping
    public ResponseEntity<List<AdmissionRecordResponseDto>> getAllRecords() {
        return ResponseEntity.ok(admissionRecordService.getAllRecords());
    }

    @PutMapping("/{recordId}/students/{studentId}")
    public ResponseEntity<Void> assignStudentToRecord(@PathVariable Long recordId, @PathVariable Long studentId) {
        admissionRecordService.assignStudentToRecord(recordId, studentId);
        return ResponseEntity.ok().build();
    }
}