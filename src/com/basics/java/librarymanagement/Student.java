package com.basics.java.librarymanagement;


	public class Student extends User {

	    private String course;

	 
	    public Student() {

	    }

	   
	    public Student(int userId, String name, String course) {
	        super(userId, name);
	        this.course = course;
	    }

	  
	    public String getCourse() {
	        return course;
	    }

	   
	    public void setCourse(String course) {
	        this.course = course;
	    }

	   
	    @Override
	    public void displayUser() {
	        super.displayUser();
	        System.out.println("Course  : " + course);
	    }
	}

