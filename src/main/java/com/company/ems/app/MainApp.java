package com.company.ems.app;

import java.util.List;
import java.util.Scanner;

import com.company.ems.exception.EmployeeNotFoundException;
import com.company.ems.model.Employee;
import com.company.ems.service.EmployeeServiceImpl;

public class MainApp {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		EmployeeServiceImpl service = new EmployeeServiceImpl();
		
		while(true)
		{
			//console menu
			System.out.println("\n============== EMPLOYEE MANAGEMENT SYSTEM =================");
			System.out.println("1. Add Employee");
		    System.out.println("2. View All Employees");
		    System.out.println("3. View Employee By ID");
		    System.out.println("4. Update Employee Salary");
		    System.out.println("5. Delete Employee");
		    System.out.println("0. Exit");
		    
		    //choice
		    System.out.println("Please, enter your choice");
		    int choice = sc.nextInt();
		    
		    //switch case
		    switch (choice) {
			case 1://Add Employee
				try {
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

			    } catch (IllegalArgumentException e) {
			        System.out.println("Input error: " + e.getMessage());
			    } catch (Exception e) {
			        System.out.println("Error: " + e.getMessage());
			    }
				
				break;
			
			case 2: // View All Employees
				try {
			        List<Employee> employees = service.getAllEmployees();

			        if (employees.isEmpty()) {
			            System.out.println("No employees found.");
			        } else {
			            System.out.println("\n--- Employee List ---");
			            for (Employee e : employees) {
			                System.out.println(e);
			            }
			        }

			    } catch (Exception e) {
			        System.out.println("Error fetching employees: " + e.getMessage());
			    }
				
				break;
				
			case 3: // View Employee By ID
				try {
			        System.out.print("Enter Employee ID: ");
			        int empId = sc.nextInt();

			        Employee employee = service.getEmployeeById(empId);

			        System.out.println("\nEmployee Details:");
			        System.out.println(employee);

			    } catch (EmployeeNotFoundException e) {
			        System.out.println(e.getMessage());
			    } catch (IllegalArgumentException e) {
			        System.out.println("Input error: " + e.getMessage());
			    } catch (Exception e) {
			        System.out.println("Error: " + e.getMessage());
			    }
	
				break;
				
			case 4: // Update Employee Salary
				try {
			        System.out.print("Enter Employee ID: ");
			        int empId = sc.nextInt();

			        System.out.print("Enter New Salary: ");
			        double newSalary = sc.nextDouble();

			        service.updateEmployeeSalary(empId, newSalary);

			        System.out.println("Employee salary updated successfully.");

			    } catch (EmployeeNotFoundException e) {
			        System.out.println(e.getMessage());
			    } catch (IllegalArgumentException e) {
			        System.out.println("Input error: " + e.getMessage());
			    } catch (Exception e) {
			        System.out.println("Error: " + e.getMessage());
			    }
	
				break;
				
			case 5: //Delete Employee
				try {
			        System.out.print("Enter Employee ID to delete: ");
			        int empId = sc.nextInt();

			        System.out.print("Are you sure you want to delete this employee? (yes/no): ");
			        String confirm = sc.next();

			        if (!confirm.equalsIgnoreCase("yes")) {
			            System.out.println("Delete operation cancelled.");
			            break;
			        }

			        service.deleteEmployeeById(empId);

			        System.out.println("Employee deleted successfully.");

			    } catch (EmployeeNotFoundException e) {
			        System.out.println(e.getMessage());
			    } catch (IllegalArgumentException e) {
			        System.out.println("Input error: " + e.getMessage());
			    } catch (Exception e) {
			        System.out.println("Error: " + e.getMessage());
			    }
	
				break;
				
			case 0:
				 System.out.println("Exiting application...");
	             sc.close();
	             System.exit(0);
				
			default:
				  System.out.println("Invalid choice. Try again.");
			}
		    
		}

	}

}
