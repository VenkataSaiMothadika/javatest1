package com.college.model;

public class Student extends Person{

	private String studentId;
	private String  department;
	private String courseName;
	
	public Student() {
		
	}
   public Student(String studentId,String  department,String courseName) {
		this.studentId = studentId;
		this.department = department;
		this.courseName = courseName;
	}
   
   public String getStudentId() {
	return studentId;
   }
   public void setStudentId(String studentId) {
	this.studentId = studentId;
   }
   public String getDepartment() {
	return department;
   }
   public void setDepartment(String department) {
	this.department = department;
   }
   public String getCourseName() {
	return courseName;
   }
   public void setCourseName(String courseName) {
	this.courseName = courseName;
   }
   
   public void displayStudentdetails() {
	   System.out.println("StudentName : " + getName());
	   System.out.println("age : " +getAge());
	   System.out.println("ContactNumber : "+getContactNumber());
	   System.out.println("student Id : "+getStudentId());
	   System.out.println("department : " +getDepartment());
	   System.out.println("coursename : " + getCourseName());
   }
   
}
