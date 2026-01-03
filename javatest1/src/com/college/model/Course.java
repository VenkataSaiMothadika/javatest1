package com.college.model;

public class Course {

	private int courseCode;
	private String courseTitle;
	private int courseFee;
	
	public Course(int courseCode, String courseTitle, int courseFee) {
		this.courseCode = courseCode;
		this.courseTitle = courseTitle;
		this.courseFee = courseFee;
	}
	public int getCourseCode() {
		return courseCode;
	}
	public void setCourseCode(int courseCode) {
		this.courseCode = courseCode;
	}
	public String getCourseTitle() {
		return courseTitle;
	}
	public void setCourseTitle(String courseTitle) {
		this.courseTitle = courseTitle;
	}
	public int getCourseFee() {
		return courseFee;
	}
	public void setCourseFee(int courseFee) {
		this.courseFee = courseFee;
	}
	
	
}
