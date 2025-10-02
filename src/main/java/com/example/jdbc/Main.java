package com.example.jdbc;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final EmployeeDAO dao = new EmployeeDAO();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== Employee CRUD App ===");
            System.out.println("1. Add employee");
            System.out.println("2. View all employees");
            System.out.println("3. Update employee");
            System.out.println("4. Delete employee");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            String choice = sc.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> addEmployee(sc);
                    case "2" -> viewEmployees();
                    case "3" -> updateEmployee(sc);
                    case "4" -> deleteEmployee(sc);
                    case "0" -> { sc.close(); System.out.println("Bye!"); return; }
                    default -> System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                System.err.println("Operation failed: " + e.getMessage());
            }
        }
    }

    private static void addEmployee(Scanner sc) {
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();
        System.out.print("Department: "); String dept = sc.nextLine();
        System.out.print("Salary: "); double salary = Double.parseDouble(sc.nextLine());
        Employee emp = new Employee(name, email, dept, salary);
        Employee created = dao.addEmployee(emp);
        System.out.println("Added: " + created);
    }

    private static void viewEmployees() {
        List<Employee> list = dao.getAllEmployees();
        if (list.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        System.out.println("\nEmployees:");
        list.forEach(System.out::println);
    }

    private static void updateEmployee(Scanner sc) {
        System.out.print("Enter employee id to update: ");
        int id = Integer.parseInt(sc.nextLine());
        Employee existing = dao.getEmployeeById(id);
        if (existing == null) {
            System.out.println("Employee not found.");
            return;
        }
        System.out.println("Leave blank to keep current value.");
        System.out.print("Name (" + existing.getName() + "): ");
        String name = sc.nextLine(); if (!name.isBlank()) existing.setName(name);
        System.out.print("Email (" + existing.getEmail() + "): ");
        String email = sc.nextLine(); if (!email.isBlank()) existing.setEmail(email);
        System.out.print("Department (" + existing.getDepartment() + "): ");
        String dept = sc.nextLine(); if (!dept.isBlank()) existing.setDepartment(dept);
        System.out.print("Salary (" + existing.getSalary() + "): ");
        String salLine = sc.nextLine(); if (!salLine.isBlank()) existing.setSalary(Double.parseDouble(salLine));
        boolean ok = dao.updateEmployee(existing);
        System.out.println(ok ? "Updated successfully." : "Update failed.");
    }

    private static void deleteEmployee(Scanner sc) {
        System.out.print("Enter employee id to delete: ");
        int id = Integer.parseInt(sc.nextLine());
        boolean ok = dao.deleteEmployee(id);
        System.out.println(ok ? "Deleted successfully." : "Delete failed (maybe id not found).");
    }
}
