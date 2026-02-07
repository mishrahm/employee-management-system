package com.company.ems.dao;

import java.util.*;

import com.company.ems.model.Employee;

public interface IEmployeeDAO {
	
	//Give me all employees from the system.
	List<Employee> getAllEmployees(); //Returning ResultSet is design crime
	
	//“Fetch exactly ONE employee using primary key.”
	Employee getEmployeeById(int empId);
	
	//“Persist a new employee into the database.”
	void addEmployee(Employee employee);
	
	//update salary of an employee
	void  updateEmployeeSalary(int empId, double newSalary);
	
	//Remove an employee permanently using primary key.
	void  deleteEmployeeById(int empId);
	

}





/**
 * DAO = contract for data access. DAO talks in domain objects, not DB rows
 
 * Why DAO is an INTERFACE -> Service layer talks to interface, not implementation (Dependency Inversion Principle)
 * Only method declarations(mapped to your problem statements)
 * 
 */

