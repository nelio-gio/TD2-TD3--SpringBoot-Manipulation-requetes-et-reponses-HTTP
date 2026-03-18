package com.etudiant.td2;

import com.etudiant.td2.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class StudentController {

    // Mémoire vive partagée
    private final List<Student> studentsEnMemoire = new ArrayList<>();



    // ROUTE A : GET /welcome?name=xxx
    @GetMapping("/welcome")
    public ResponseEntity<String> welcome(
            @RequestParam(required = false) String name) {

        if (name == null || name.isBlank()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Erreur 400 : le paramètre 'name' est obligatoire.");
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Welcome " + name);
    }


    // ROUTE B : POST /students
    @PostMapping("/students")
    public ResponseEntity<?> ajouterStudents(
            @RequestBody List<Student> nouveauxStudents) {

        try {
            studentsEnMemoire.addAll(nouveauxStudents);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(studentsEnMemoire);

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur 500 : problème lors du traitement de la requête.");
        }
    }



    // ROUTE C : GET /students
    @GetMapping("/students")
    public ResponseEntity<?> getStudents(
            @RequestHeader(value = "Accept", required = false) String acceptHeader) {

        try {
            if (acceptHeader == null) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body("Erreur 400 : l'en-tête 'Accept' est obligatoire.");
            }

            if ("text/plain".equals(acceptHeader)) {
                String noms = studentsEnMemoire.stream()
                        .map(s -> s.getFirstName() + " " + s.getLastName())
                        .collect(Collectors.joining(", "));

                return ResponseEntity
                        .status(HttpStatus.OK)
                        .body(noms);
            }

            if ("application/json".equals(acceptHeader)) {
                return ResponseEntity
                        .status(HttpStatus.OK)
                        .body(studentsEnMemoire);
            }

            return ResponseEntity
                    .status(HttpStatus.NOT_IMPLEMENTED)
                    .body("Erreur 501 : Format non supporté.");

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur 500 : problème lors du traitement de la requête.");
        }
    }
}
