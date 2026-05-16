package com.demo.service;

import com.demo.model.Student;
import com.demo.repository.StudentRepository;

import java.util.List;

public class StudentService {

    private final StudentRepository repository =
            new StudentRepository();

    public void createStudent(String name) {

        System.out.println("Writing to MASTER...");

        repository.insertStudent(name);
    }

    public void displayStudents() {

        System.out.println("Reading from REPLICA...");

        List<Student> students =
                repository.getAllStudents();

        for (Student student : students) {
            System.out.println(student);
        }
    }
}