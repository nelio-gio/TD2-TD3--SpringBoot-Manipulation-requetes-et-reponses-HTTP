package com.etudiant.td4.validator;

import com.etudiant.td4.exception.BadRequestException;
import com.etudiant.td4.model.Student;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StudentValidator {

    // Valide une liste de students
    public void validate(List<Student> students) {

        for (Student student : students) {

            if (student.getReference() == null || student.getReference().isBlank()) {
                throw new BadRequestException("reference cannot be null or blank");
            }

            if (student.getFirstName() == null || student.getFirstName().isBlank()) {
                throw new BadRequestException("firstName cannot be null or blank");
            }

            if (student.getLastName() == null || student.getLastName().isBlank()) {
                throw new BadRequestException("lastName cannot be null or blank");
            }
        }
    }
}
