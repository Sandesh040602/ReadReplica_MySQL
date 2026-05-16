package com.demo.repository;
import java.util.ArrayList;
import java.util.List;

import com.demo.config.DatabaseConfig;
import com.demo.model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class StudentRepository {

    // WRITE → MASTER
    public void insertStudent(String name) {

        String sql = "INSERT INTO students(name) VALUES (?)";

        try (
                Connection connection =
                        DatabaseConfig.getWriteConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(1, name);

            int rows = statement.executeUpdate();

            System.out.println(
                    "Inserted into MASTER. Rows affected: " + rows
            );

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    // READ → REPLICA
    public List<Student> getAllStudents() {

        List<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM students";

        try (
                Connection connection =
                        DatabaseConfig.getReadConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql);

                ResultSet resultSet = statement.executeQuery()
        ) {

            while (resultSet.next()) {

                Student student = new Student(
                        resultSet.getInt("id"),
                        resultSet.getString("name")
                );

                students.add(student);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return students;
    }
}