package com.company.ems.service;

import java.util.List;

import com.company.ems.model.Employee;
import com.company.ems.dao.*;
import com.company.ems.exception.EmployeeNotFoundException;
import com.company.ems.service.*;

public class EmployeeServiceImpl implements IEmployeeService {
	private IEmployeeDAO employeeDAO = new EmployeeDAOImpl();


	@Override
	public List<Employee> getAllEmployees() {
		return employeeDAO.getAllEmployees();
	}

	@Override
	public Employee getEmployeeById(int empId) {
		
		if (empId <= 0) {
            throw new IllegalArgumentException("Employee ID must be positive");
        }
		Employee employee = employeeDAO.getEmployeeById(empId); //return emps object.
		if(employee == null) {
			 throw new EmployeeNotFoundException("Employee not found with id: " + empId);
		}
		return employee;
	}

	@Override
	public void addEmployee(Employee employee) {
		
		// null check -> Prevents NullPointerException chaos
		if (employee == null) {
            throw new IllegalArgumentException("Employee object cannot be null");
        }
		//Validate empId
        if (employee.getEmpId() <= 0) {
            throw new IllegalArgumentException("Employee ID must be positive");
        }
        //Validate name
        if (employee.getName() == null || employee.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name is required");
        }
        //Validate department
        if(employee.getDepartment() == null || employee.getDepartment().trim().isEmpty()) {
        	throw new RuntimeException("Department is required");
        }
        //Validate salary
        if(employee.getSalary() <= 0) {
        	throw new RuntimeException("Salary must be greater than zero");	
        }
        //calling DAO 
        employeeDAO.addEmployee(employee); //No return value. No printing.

	}

	@Override
	public void updateEmployeeSalary(int empId, double newSalary) {
		
		 if (empId <= 0) {
	            throw new IllegalArgumentException("Employee ID must be positive");
	        }
		 if (newSalary <= 0) {
	            throw new IllegalArgumentException("New salary must be greater than zero");
	        }
		 Employee employee = employeeDAO.getEmployeeById(empId);
		    if (employee == null) {
		        throw new EmployeeNotFoundException("Employee not found with id: " + empId);
		    }
		//calling DAO  
		 employeeDAO.updateEmployeeSalary(empId, newSalary);
		

	}

	@Override
	public void deleteEmployeeById(int empId) {
		 if (empId <= 0) {
	            throw new IllegalArgumentException("Employee ID must be positive");
	        }
		 //checkif exist then delete
		Employee employee = employeeDAO.getEmployeeById(empId);
		if(employee == null) {
		    throw new EmployeeNotFoundException("Cannot delete. Employee not found with id: " + empId);
		}
		employeeDAO.deleteEmployeeById(empId);
	}

}










