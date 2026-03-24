package com.etudiant.td4.controller;

import com.etudiant.td4.exception.BadRequestException;
import com.etudiant.td4.model.Student;
import com.etudiant.td4.service.StudentService;
import com.etudiant.td4.validator.StudentValidator;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
public class StudentController {

    // Injection des dépendances
    private final StudentValidator studentValidator;
    private final StudentService studentService;

    public StudentController(StudentValidator studentValidator,
                             StudentService studentService) {
        this.studentValidator = studentValidator;
        this.studentService   = studentService;
    }


    // GET /welcome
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


    // POST /students
    @PostMapping("/students")
    public ResponseEntity<?> createStudents(
            @RequestBody List<Student> nouveauxStudents) {

        try {
            studentValidator.validate(nouveauxStudents);

            List<Student> tous = studentService.saveAll(nouveauxStudents);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(tous);

        } catch (BadRequestException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Erreur 400 : " + e.getMessage());

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur 500 : problème lors du traitement.");
        }
    }


    // GET /students
    @GetMapping("/students")
    public ResponseEntity<?> getStudents(
            @RequestHeader(value = "Accept", required = false) String acceptHeader) {

        try {
            if (acceptHeader == null) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body("Erreur 400 : l'en-tête 'Accept' est obligatoire.");
            }

            List<Student> tous = studentService.getAll();

            if ("text/plain".equals(acceptHeader)) {
                String noms = tous.stream()
                        .map(s -> s.getFirstName() + " " + s.getLastName())
                        .collect(Collectors.joining(", "));
                return ResponseEntity.status(HttpStatus.OK).body(noms);
            }

            if ("application/json".equals(acceptHeader)) {
                return ResponseEntity.status(HttpStatus.OK).body(tous);
            }

            return ResponseEntity
                    .status(HttpStatus.NOT_IMPLEMENTED)
                    .body("Erreur 501 : Format non supporté.");

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur 500 : problème lors du traitement.");
        }
    }
}