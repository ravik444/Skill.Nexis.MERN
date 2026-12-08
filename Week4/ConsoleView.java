package com.week4.studentmanagement.view;

import com.week4.studentmanagement.model.Student;

import java.util.List;
import java.util.Scanner;

/**
 * View layer: displays menus and collects user input.
 */
public class ConsoleView {
    private final Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        System.out.println("\n========== STUDENT MANAGEMENT SYSTEM ==========");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    public int readMenuChoice() {
        return readInt();
    }

    public Student readNewStudent() {
        System.out.println("\n--- Add Student ---");
        String name = readRequiredText("Enter name: ");
        String email = readRequiredText("Enter email: ");
        String course = readRequiredText("Enter course: ");
        double marks = readMarks("Enter marks (0-100): ");
        return new Student(name, email, course, marks);
    }

    public Student readUpdatedStudent(int id) {
        System.out.println("\n--- Update Student (ID: " + id + ") ---");
        String name = readRequiredText("Enter new name: ");
        String email = readRequiredText("Enter new email: ");
        String course = readRequiredText("Enter new course: ");
        double marks = readMarks("Enter new marks (0-100): ");
        return new Student(id, name, email, course, marks);
    }

    public int readStudentId(String prompt) {
        System.out.print(prompt);
        int id = readInt();
        while (id <= 0) {
            System.out.print("ID must be positive. Try again: ");
            id = readInt();
        }
        return id;
    }

    private String readRequiredText(String prompt) {
        System.out.print(prompt);
        String value = scanner.nextLine().trim();
        while (value.isEmpty()) {
            System.out.print("This field cannot be empty. Try again: ");
            value = scanner.nextLine().trim();
        }
        return value;
    }

    private double readMarks(String prompt) {
        System.out.print(prompt);
        while (true) {
            try {
                double marks = Double.parseDouble(scanner.nextLine().trim());
                if (marks >= 0 && marks <= 100) {
                    return marks;
                }
                System.out.print("Marks must be between 0 and 100. Try again: ");
            } catch (NumberFormatException exception) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    private int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException exception) {
                System.out.print("Enter a valid whole number: ");
            }
        }
    }

    public void displayStudents(List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n--------------------------------------------------------------------------------");
        System.out.printf("%-6s %-22s %-28s %-16s %-8s%n",
                "ID", "NAME", "EMAIL", "COURSE", "MARKS");
        System.out.println("--------------------------------------------------------------------------------");
        for (Student student : students) {
            displayStudent(student);
        }
        System.out.println("--------------------------------------------------------------------------------");
    }

    public void displayStudent(Student student) {
        System.out.println("\nStudent Details");
        System.out.println("ID     : " + student.getId());
        System.out.println("Name   : " + student.getName());
        System.out.println("Email  : " + student.getEmail());
        System.out.println("Course : " + student.getCourse());
        System.out.println("Marks  : " + student.getMarks());
    }

    public void showMessage(String message) {
        System.out.println(message);
    }

    public void close() {
        scanner.close();
    }
}
