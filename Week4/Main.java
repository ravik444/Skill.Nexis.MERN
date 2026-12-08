package com.week4.studentmanagement;

import com.week4.studentmanagement.config.DatabaseConnection;
import com.week4.studentmanagement.controller.StudentController;
import com.week4.studentmanagement.dao.StudentDAO;
import com.week4.studentmanagement.view.ConsoleView;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        // Test database connectivity before starting the application.
        try (Connection ignored = DatabaseConnection.getConnection()) {
            System.out.println("Database connected successfully.");
        } catch (SQLException exception) {
            System.out.println("Unable to connect to MySQL.");
            System.out.println("Details: " + exception.getMessage());
            System.out.println("Follow the database setup instructions in README.md.");
            return;
        }

        StudentDAO studentDAO = new StudentDAO();
        ConsoleView view = new ConsoleView();
        StudentController controller = new StudentController(studentDAO, view);
        controller.start();
    }
}
