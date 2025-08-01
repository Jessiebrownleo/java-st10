package com.example.st10.service;

import com.example.st10.dto.StudentDTO;
import com.example.st10.exception.ResourceNotFoundException;
import com.example.st10.model.Student;
import com.example.st10.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;
    public List<Student> getStudents(){
        return  studentRepository.findAll();
    }
    public Student getStudent(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", "id", id));
    }
    public void addStudent(StudentDTO student) {
        Student newStudent = new Student();
        newStudent.setName(student.getName());
        newStudent.setSex(student.getSex());
        newStudent.setEmail(student.getEmail());
        newStudent.setScore(student.getScore());
        studentRepository.save(newStudent);
    }
    public void updateStudent(Long id, StudentDTO request) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", "id", id));
        
        student.setName(request.getName());
        student.setSex(request.getSex());
        student.setEmail(request.getEmail());
        student.setScore(request.getScore());
        studentRepository.save(student);
    }
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Student", "id", id);
        }
        studentRepository.deleteById(id);
    }
}
