import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }

    public String toFileRecord() {
        return id + "|" + name + "|" + department + "|" + salary;
    }

    public void display() {
        System.out.printf("%-8d %-20s %-18s Rs. %.2f%n",
                id, name, department, salary);
    }
}

public class EmployeeManagementSystem {
    private static final String FILE_NAME = "employees.txt";
    private static final ArrayList<Employee> employees = new ArrayList<>();

    private static void addEmployee(Scanner sc) {
        try {
            System.out.print("Enter employee ID: ");
            int id = Integer.parseInt(sc.nextLine().trim());

            for (Employee e : employees) {
                if (e.getId() == id) {
                    System.out.println("An employee with this ID already exists.");
                    return;
                }
            }

            System.out.print("Enter employee name: ");
            String name = sc.nextLine().trim();

            System.out.print("Enter department: ");
            String department = sc.nextLine().trim();

            System.out.print("Enter salary: ");
            double salary = Double.parseDouble(sc.nextLine().trim());

            if (id <= 0 || name.isEmpty() || department.isEmpty() || salary < 0) {
                System.out.println("Invalid input. ID must be positive and salary cannot be negative.");
                return;
            }

            employees.add(new Employee(id, name, department, salary));
            System.out.println("Employee added successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. ID and salary must be numeric.");
        }
    }

    private static void displayEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employee records found.");
            return;
        }

        System.out.printf("%-8s %-20s %-18s %s%n",
                "ID", "Name", "Department", "Salary");
        for (Employee employee : employees) {
            employee.display();
        }
    }

    private static void saveEmployees() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Employee employee : employees) {
                writer.write(employee.toFileRecord());
                writer.newLine();
            }
            System.out.println("Employee records saved to " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Unable to save records: " + e.getMessage());
        }
    }

    private static void loadEmployees() {
        employees.clear();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\\\|", -1);

                if (data.length == 4) {
                    try {
                        int id = Integer.parseInt(data[0]);
                        String name = data[1];
                        String department = data[2];
                        double salary = Double.parseDouble(data[3]);

                        if (id > 0 && !name.isEmpty() && !department.isEmpty() && salary >= 0) {
                            employees.add(new Employee(id, name, department, salary));
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Skipping invalid record: " + line);
                    }
                } else {
                    System.out.println("Skipping malformed record: " + line);
                }
            }
            System.out.println("Employee records loaded.");
        } catch (IOException e) {
            System.out.println("Could not load file (it may not exist yet): " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        loadEmployees();

        int choice = 0;
        do {
            System.out.println("\\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Save Employees to File");
            System.out.println("4. Load Employees from File");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine().trim());

                switch (choice) {
                    case 1:
                        addEmployee(sc);
                        break;
                    case 2:
                        displayEmployees();
                        break;
                    case 3:
                        saveEmployees();
                        break;
                    case 4:
                        loadEmployees();
                        break;
                    case 5:
                        saveEmployees();
                        System.out.println("Exiting Employee Management System.");
                        break;
                    default:
                        System.out.println("Invalid choice. Please select 1 to 5.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid numeric menu choice.");
            }
        } while (choice != 5);

        sc.close();
    }
}
