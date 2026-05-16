package com.demo;

import com.demo.service.StudentService;

public class App {

    public static void main(String[] args) {

        StudentService service =
                new StudentService();


        // WRITE TO MASTER
        service.createStudent("Alice");


        System.out.println(
                "Waiting 12 seconds for replica sync..."
        );

        try {
            Thread.sleep(12000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        // READ FROM REPLICA
        service.displayStudents();
    }
}