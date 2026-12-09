package com.example.filterDemo.service;

import com.example.filterDemo.dto.Student;
import com.example.filterDemo.repository.StudentRepository;

import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class StudentService
{
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository)
    {
        this.studentRepository = studentRepository;
    }

    public void createStudent(Student student)
    {
        studentRepository.save(student);
        System.out.println("Student stored: " + student.getName());
    }

    public Student getStudentById(Long id)
    {
        return studentRepository.findById(id);
    }

    public Map<Long, Student> getAllStudents()
    {
        return studentRepository.findAll();
    }

}
