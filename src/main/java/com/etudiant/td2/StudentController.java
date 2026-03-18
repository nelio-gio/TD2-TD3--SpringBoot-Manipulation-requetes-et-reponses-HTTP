package com.etudiant.td2;

import com.etudiant.td2.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class StudentController {

    // Mémoire vive : liste partagée entre toutes les requêtes
    private final List<Student> studentsEnMemoire = new ArrayList<>();


    // ROUTE A : GET /welcome?name=xxx
    @GetMapping("/welcome")
    public String welcome(@RequestParam String name) {
        return "Welcome " + name;
    }


    // ROUTE B : POST /students
    @PostMapping("/students")
    public String ajouterStudents(@RequestBody List<Student> nouveauxStudents) {

        studentsEnMemoire.addAll(nouveauxStudents);

        return studentsEnMemoire.stream()
                .map(s -> s.getFirstName() + " " + s.getLastName())
                .collect(Collectors.joining(", "));
    }


    // ROUTE C : GET /students
    @GetMapping("/students")
    public String getStudents(@RequestHeader("Accept") String acceptHeader) {

        if ("text/plain".equals(acceptHeader)) {
            return studentsEnMemoire.stream()
                    .map(s -> s.getFirstName() + " " + s.getLastName())
                    .collect(Collectors.joining(", "));
        } else {
            return "Format non supporté";
        }
    }
}
