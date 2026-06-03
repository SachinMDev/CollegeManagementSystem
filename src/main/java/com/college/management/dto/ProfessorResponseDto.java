package com.college.management.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProfessorResponseDto {
    private Long id;
    private String title;
    private List<String> subjectTitles;
    private List<String> studentNames;
}
