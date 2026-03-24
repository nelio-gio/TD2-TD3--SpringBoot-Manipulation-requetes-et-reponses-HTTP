package com.etudiant.td4.service;

import com.etudiant.td4.model.Student;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class StudentService {

    // Mémoire vive — c'est ici qu'on stocke les students
    private final List<Student> studentsEnMemoire = new ArrayList<>();

    public List<Student> saveAll(List<Student> nouveauxStudents) {
        studentsEnMemoire.addAll(nouveauxStudents);
        return studentsEnMemoire;
    }

    public List<Student> getAll() {
        return studentsEnMemoire;
    }
}