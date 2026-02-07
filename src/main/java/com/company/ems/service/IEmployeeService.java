package com.company.ems.service;

import java.util.List;

import com.company.ems.model.Employee;

//This mirrors DAO but does NOT expose JDBC.
public interface IEmployeeService {
	
	List<Employee> getAllEmployees();

    Employee getEmployeeById(int empId);

    void addEmployee(Employee employee);

    void updateEmployeeSalary(int empId, double newSalary);

    void deleteEmployeeById(int empId);

}
