package com.college.management.service.impl;

import com.college.management.dto.AdmissionRecordRequestDto;
import com.college.management.dto.AdmissionRecordResponseDto;
import com.college.management.entity.AdmissionRecord;
import com.college.management.entity.Student;
import com.college.management.exception.ResourceNotFoundException;
import com.college.management.repository.AdmissionRecordRepository;
import com.college.management.repository.StudentRepository;
import com.college.management.service.AdmissionRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class AdmissionRecordServiceImpl implements AdmissionRecordService {

    private final AdmissionRecordRepository recordRepository;
    private final StudentRepository studentRepository;

    @Override
    public AdmissionRecordResponseDto createRecord(AdmissionRecordRequestDto dto) {
        AdmissionRecord record = new AdmissionRecord();
        record.setFees(dto.getFees());
        if (dto.getStudentId() != null) {
            Student student = studentRepository.findById(dto.getStudentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
            record.setStudent(student);
        }
        AdmissionRecord saved = recordRepository.save(record);
        return mapToResponse(saved);
    }

    @Override
    public AdmissionRecordResponseDto getRecordById(Long id) {
        AdmissionRecord record = recordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Record not found with id: " + id));
        return mapToResponse(record);
    }

    @Override
    public List<AdmissionRecordResponseDto> getAllRecords() {
        return recordRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void assignStudentToRecord(Long recordId, Long studentId) {
        AdmissionRecord record = recordRepository.findById(recordId)
                .orElseThrow(() -> new ResourceNotFoundException("Record not found"));
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        record.setStudent(student);
        recordRepository.save(record);
    }

    private AdmissionRecordResponseDto mapToResponse(AdmissionRecord record) {
        AdmissionRecordResponseDto dto = new AdmissionRecordResponseDto();
        dto.setId(record.getId());
        dto.setFees(record.getFees());
        if (record.getStudent() != null) {
            dto.setStudentId(record.getStudent().getId());
            dto.setStudentName(record.getStudent().getName());
        }
        return dto;
    }
}