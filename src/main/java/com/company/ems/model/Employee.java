package com.company.ems.model;

public class Employee {
	
	///Fields represent columns in DB.
	private int empId; 
	private String name;
	private String department;
	private double salary;
	
	///Constructor -> control how objects are created.
	//No-Argument - required by frameworks.
	public Employee() {
    }
	//Parameterized Constructor - business logic and DAO efficiency
    public Employee(int empId, String name, String department, double salary) {
        this.empId = empId;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
    
    ///Getters & Setters
	public int getEmpId() {
		return empId;
	}
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
    @Override
    public String toString() {
        return "Employee [empId=" + empId
                + ", name=" + name
                + ", department=" + department
                + ", salary=" + salary + "]";
    }

    

	

}
