package com.company.ems.app;

import java.util.List;
import java.util.Scanner;

import com.company.ems.exception.EmployeeNotFoundException;
import com.company.ems.model.Employee;
import com.company.ems.service.EmployeeServiceImpl;

/**
 * Main console application for Employee Management System.
 * Demonstrates layered architecture using DAO and Service layers.
 */

public class MainApp {

    // Toggle this flag:
    // true  -> Developer mode (prints full stack trace)
    // false -> User mode (clean messages only)
    private static final boolean DEV_MODE = true;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeServiceImpl service = new EmployeeServiceImpl();
        
        System.out.println("=======================================");
        System.out.println("  Welcome to Employee Management System ");
        System.out.println("=======================================");


        while (true) {

            System.out.println("\n");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. View Employee By ID");
            System.out.println("4. Update Employee Salary");
            System.out.println("5. Delete Employee");
            System.out.println("0. Exit");

            System.out.print("Please, enter your choice: ");
            int choice = sc.nextInt();

            try {

                switch (choice) {

                case 1: // Add Employee
                    addEmployee(sc, service);
                    break;

                case 2: // View All Employees
                    viewAllEmployees(service);
                    break;

                case 3: // View Employee By ID
                    viewEmployeeById(sc, service);
                    break;

                case 4: // Update Salary
                    updateSalary(sc, service);
                    break;

                case 5: // Delete Employee
                    deleteEmployee(sc, service);
                    break;

                case 0:
                    System.out.println("Exiting application...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Try again.");
                }

            } catch (EmployeeNotFoundException e) {
                System.out.println(e.getMessage());

            } catch (IllegalArgumentException e) {
                System.out.println("Input error: " + e.getMessage());

            } catch (Exception e) {
                handleException(e);
            }
        }
    }//End of main() method.

    // ================= Helper Methods =================

    private static void addEmployee(Scanner sc, EmployeeServiceImpl service) {
        System.out.print("Enter Employee ID: ");
        int empId = sc.nextInt();

        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Department: ");
        String department = sc.next();

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        Employee emp = new Employee(empId, name, department, salary);
        service.addEmployee(emp);

        System.out.println("Employee added successfully.");
    }

    private static void viewAllEmployees(EmployeeServiceImpl service) {
        List<Employee> employees = service.getAllEmployees();

        if (employees.isEmpty()) {
            System.out.println("No employees found.");
        } else {
            System.out.println("\n--- Employee List ---");
            employees.forEach(System.out::println);
        }
    }

    private static void viewEmployeeById(Scanner sc, EmployeeServiceImpl service) {
        System.out.print("Enter Employee ID: ");
        int empId = sc.nextInt();

        Employee employee = service.getEmployeeById(empId);
        System.out.println("\nEmployee Details:");
        System.out.println(employee);
    }

    private static void updateSalary(Scanner sc, EmployeeServiceImpl service) {
        System.out.print("Enter Employee ID: ");
        int empId = sc.nextInt();

        System.out.print("Enter New Salary: ");
        double newSalary = sc.nextDouble();

        service.updateEmployeeSalary(empId, newSalary);
        System.out.println("Employee salary updated successfully.");
    }

    private static void deleteEmployee(Scanner sc, EmployeeServiceImpl service) {
        System.out.print("Enter Employee ID to delete: ");
        int empId = sc.nextInt();

        System.out.print("Are you sure you want to delete this employee? (yes/no): ");
        String confirm = sc.next();

        if (!confirm.equalsIgnoreCase("yes")) {
            System.out.println("Delete operation cancelled.");
            return;
        }

        service.deleteEmployeeById(empId);
        System.out.println("Employee deleted successfully.");
    }

    // ================= Centralized Exception Handling =================

    private static void handleException(Exception e) {

        System.out.println("Something went wrong while processing your request.");

        if (DEV_MODE) {
            System.out.println("\n--- Developer Diagnostic Information ---");
            e.printStackTrace();

            // Print ROOT cause only (pure gold for JDBC debugging)
            if (e.getCause() != null) {
                System.out.println("\n--- Root Cause ---");
                e.getCause().printStackTrace();
            }
        }
    }
}
