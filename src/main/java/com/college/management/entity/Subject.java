package com.college.management.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "subjects")
@Getter
@Setter
@NoArgsConstructor
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "professor_id")
    private Professor professor;

    @ManyToMany(mappedBy = "subjects")
    private List<Student> students = new ArrayList<>();


    public void addStudent(Student student) {
        students.add(student);
        student.getSubjects().add(this);
    }

    public void removeStudent(Student student) {
        students.remove(student);
        student.getSubjects().remove(this);
    }
}