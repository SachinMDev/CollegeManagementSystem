package com.college.management.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdmissionRecordResponseDto {
    private Long id;
    private Integer fees;
    private Long studentId;
    private String studentName;
}
