package com.college.management.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "professors")
@Getter
@Setter
@NoArgsConstructor
public class Professor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @OneToMany(mappedBy = "professor", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Subject> subjects = new ArrayList<>();

    @ManyToMany
    @JoinTable(
            name = "professor_student",
            joinColumns = @JoinColumn(name = "professor_id"),
            inverseJoinColumns = @JoinColumn(name = "student_id")
    )
    private List<Student> students = new ArrayList<>();


    public void addSubject(Subject subject) {
        subjects.add(subject);
        subject.setProfessor(this);
    }

    public void removeSubject(Subject subject) {
        subjects.remove(subject);
        subject.setProfessor(null);
    }

    public void addStudent(Student student) {
        students.add(student);
        student.getProfessors().add(this);
    }

    public void removeStudent(Student student) {
        students.remove(student);
        student.getProfessors().remove(this);
    }
}