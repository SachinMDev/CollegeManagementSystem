package com.college.management.service;

import com.college.management.dto.AdmissionRecordRequestDto;
import com.college.management.dto.AdmissionRecordResponseDto;
import java.util.List;

public interface AdmissionRecordService {
    AdmissionRecordResponseDto createRecord(AdmissionRecordRequestDto dto);
    AdmissionRecordResponseDto getRecordById(Long id);
    List<AdmissionRecordResponseDto> getAllRecords();
    void assignStudentToRecord(Long recordId, Long studentId);
}