package com.company.ems.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.company.ems.model.Employee;
import com.company.ems.utils.DBUtil;

public class EmployeeDAOImpl implements IEmployeeDAO {


	@Override
	public List<Employee> getAllEmployees() {
		String sql = "SELECT emp_id, name, department, salary FROM employee";
		List<Employee> employees = new ArrayList<>(); 
		try(
				Connection cn = DBUtil.getConnection();
				PreparedStatement pst = cn.prepareStatement(sql);
				ResultSet rst = pst.executeQuery();){			
			//execute 
			while(rst.next()) {
				
				/* Way-1 Manual row-to-object Mapping. 
				Employee emp = new Employee();
				
				emp.setEmpId(rst.getInt("emp_id")); //using setter 
				emp.setName(rst.getString("name"));
				emp.setDepartment(rst.getString("department"));
				emp.setSalary(rst.getDouble("salary"));
				
				//adding emp into list
				employees.add(emp);
				*/
				
				//Way-2 Constructor-based Mapping
				// Column->emp_id, name, department, salary
				//Employee emp = new Employee(rst.getInt(1), rst.getString(2), rst.getString(3), rst.getDouble(4));
				Employee emp = new Employee(rst.getInt("emp_id"), rst.getString("name"), rst.getString("department"), rst.getDouble("salary"));
				employees.add(emp);
			}	
		}catch (SQLException  e) {
			throw new RuntimeException("Error fetching employees", e);
		}
		return employees;
	}

	@Override
	public Employee getEmployeeById(int empId) {
		String sql = "SELECT emp_id, name, department, salary FROM employee WHERE emp_id = ?";
		try (
				Connection cn = DBUtil.getConnection(); 
				PreparedStatement pst = cn.prepareStatement(sql);){	
			
			// set IN params --> emp_id
			// void setInt(int parameterIndex, int x) throws SQLException;
			pst.setInt(1, empId);
			
			//execute query.
			try(ResultSet rst = pst.executeQuery()){
				if(rst.next()) {
					Employee emp = new Employee();
					
					emp.setEmpId(rst.getInt("emp_id"));
					emp.setName(rst.getString("name"));
					emp.setDepartment(rst.getString("department"));
					emp.setSalary(rst.getDouble("salary"));
					
					return emp;	
				}	
			}
		}//rst.close; pst.close, cn.close
		catch (SQLException e) {
			throw new RuntimeException("Error fetching employee with id " + empId, e);
		}
		return null;  // employee not found
	}

	@Override
	public void addEmployee(Employee employee) {
		String sql = "insert into employee(emp_id, name, department, salary) values (?,?,?,?)";
		try(
				Scanner sc = new Scanner(System.in);
				Connection cn = DBUtil.getConnection();
				PreparedStatement pst = cn.prepareStatement(sql);
				){
		
			// set IN params - employee object
			 pst.setInt(1, employee.getEmpId());
		     pst.setString(2, employee.getName());
		     pst.setString(3, employee.getDepartment());
		     pst.setDouble(4, employee.getSalary());
		     
			int rowsAffected  = pst.executeUpdate();
			
			 if (rowsAffected == 0) {
	                throw new RuntimeException("Failed to insert employee");
	            }
		}catch(SQLException e) {
			throw new RuntimeException("Error adding employee", e);
		}

	}

	@Override
	public void updateEmployeeSalary(int empId, double newSalary) {
        String sql = "UPDATE employee SET salary = ? WHERE emp_id = ?";
        try (Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
        	
              //set IN - empId, newSalary
               ps.setDouble(1, newSalary);
               ps.setInt(2, empId);

               int rowsAffected = ps.executeUpdate();

               if (rowsAffected == 0) {
                   throw new RuntimeException("Employee with id " + empId + " not found");
               }

           } catch (SQLException e) {
               throw new RuntimeException("Error updating salary for employee id " + empId, e);
           }
	}

	@Override
	public void deleteEmployeeById(int empId) {
        String sql = "DELETE FROM employee WHERE emp_id = ?";
        try (
        		Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

               ps.setInt(1, empId);

               int rowsAffected = ps.executeUpdate();

               if (rowsAffected == 0) {
                   throw new RuntimeException("Employee with id " + empId + " not found");
               }

           } catch (SQLException e) {
               throw new RuntimeException("Error deleting employee with id " + empId, e);
           }
	}

}
