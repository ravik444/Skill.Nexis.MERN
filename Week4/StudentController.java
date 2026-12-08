package com.week4.studentmanagement.controller;

import com.week4.studentmanagement.dao.StudentDAO;
import com.week4.studentmanagement.model.Student;
import com.week4.studentmanagement.view.ConsoleView;

import java.sql.SQLException;

/**
 * Controller layer: connects the view with the DAO/model.
 */
public class StudentController {
    private final StudentDAO studentDAO;
    private final ConsoleView view;

    public StudentController(StudentDAO studentDAO, ConsoleView view) {
        this.studentDAO = studentDAO;
        this.view = view;
    }

    public void start() {
        boolean running = true;

        while (running) {
            view.showMenu();
            int choice = view.readMenuChoice();

            try {
                switch (choice) {
                    case 1:
                        if (studentDAO.addStudent(view.readNewStudent())) {
                            view.showMessage("Student added successfully.");
                        }
                        break;

                    case 2:
                        view.displayStudents(studentDAO.getAllStudents());
                        break;

                    case 3:
                        showStudentById();
                        break;

                    case 4:
                        updateStudent();
                        break;

                    case 5:
                        deleteStudent();
                        break;

                    case 0:
                        running = false;
                        view.showMessage("Thank you for using Student Management System.");
                        break;

                    default:
                        view.showMessage("Invalid choice. Please select 0 to 5.");
                }
            } catch (SQLException exception) {
                view.showMessage("Database error: " + exception.getMessage());
                view.showMessage("Check MySQL service, database setup and DB credentials.");
            }
        }
        view.close();
    }

    private void showStudentById() throws SQLException {
        int id = view.readStudentId("Enter student ID: ");
        Student student = studentDAO.getStudentById(id);
        if (student == null) {
            view.showMessage("Student not found.");
        } else {
            view.displayStudent(student);
        }
    }

    private void updateStudent() throws SQLException {
        int id = view.readStudentId("Enter student ID to update: ");
        if (studentDAO.getStudentById(id) == null) {
            view.showMessage("Student not found.");
            return;
        }

        Student updatedStudent = view.readUpdatedStudent(id);
        if (studentDAO.updateStudent(updatedStudent)) {
            view.showMessage("Student updated successfully.");
        } else {
            view.showMessage("Student could not be updated.");
        }
    }

    private void deleteStudent() throws SQLException {
        int id = view.readStudentId("Enter student ID to delete: ");
        if (studentDAO.deleteStudent(id)) {
            view.showMessage("Student deleted successfully.");
        } else {
            view.showMessage("Student not found.");
        }
    }
}
