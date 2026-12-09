package com.example.filterDemo.repository;

import com.example.filterDemo.dto.Student;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {

    private final Map<Long, Student> students = new HashMap<>();

    public synchronized Student save(Student student) {
        students.put(student.getId(), student);
        return student;
    }

    public synchronized Student findById(Long id) {
        return students.get(id);
    }

    public synchronized Map<Long, Student> findAll() {
        return new HashMap<>(students);
    }
}
