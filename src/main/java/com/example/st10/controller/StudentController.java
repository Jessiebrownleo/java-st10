package com.example.st10.controller;

import com.example.st10.dto.StudentDTO;
import com.example.st10.dto.SuccessResponse;
import com.example.st10.model.Student;
import com.example.st10.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @GetMapping
    public ResponseEntity<SuccessResponse> getStudents() {
        List<Student> students = studentService.getStudents();
        SuccessResponse response = new SuccessResponse(
                HttpStatus.OK.value(),
                "Students retrieved successfully",
                students
        );
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<SuccessResponse> addStudent(@RequestBody StudentDTO student) {
        studentService.addStudent(student);
        SuccessResponse response = new SuccessResponse(
                HttpStatus.CREATED.value(),
                "Student added successfully"
        );
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<SuccessResponse> getStudentById(@PathVariable Long id) {
        Student student = studentService.getStudent(id);
        SuccessResponse response = new SuccessResponse(
                HttpStatus.OK.value(),
                "Student retrieved successfully",
                student
        );
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SuccessResponse> updateStudent(@PathVariable Long id,
                                                        @RequestBody StudentDTO request) {
        studentService.updateStudent(id, request);
        SuccessResponse response = new SuccessResponse(
                HttpStatus.OK.value(),
                "Student updated successfully"
        );
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<SuccessResponse> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        SuccessResponse response = new SuccessResponse(
                HttpStatus.OK.value(),
                "Student deleted successfully"
        );
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
