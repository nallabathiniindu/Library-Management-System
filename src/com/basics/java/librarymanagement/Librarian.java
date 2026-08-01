package com.basics.java.librarymanagement;

	public class Librarian extends User {

	    private String employeeId;

	
	    public Librarian() {

	    }

	   
	    public Librarian(int userId, String name, String employeeId) {
	        super(userId, name);
	        this.employeeId = employeeId;
	    }


	    public String getEmployeeId() {
	        return employeeId;
	    }


	    public void setEmployeeId(String employeeId) {
	        this.employeeId = employeeId;
	    }

	    @Override
	    public void displayUser() {
	        super.displayUser();
	        System.out.println("Employee ID : " + employeeId);
	    }
	}

