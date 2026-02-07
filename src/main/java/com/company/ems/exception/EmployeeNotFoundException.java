package com.company.ems.exception;

/**
 * Custom exception to indicate employee does not exist.
 * 
 * This is a BUSINESS exception, not a technical one.
 */
public class EmployeeNotFoundException extends RuntimeException{

	public EmployeeNotFoundException(String message) {
		super(message);
	}
	

}
