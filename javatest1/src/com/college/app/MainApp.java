package com.college.app;

import java.util.Scanner;

import com.college.model.Student;
import com.college.service.StudentService;


public class MainApp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student Name:");
		String name = sc.nextLine();
		System.out.println("Enter Age:");
		int age = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter Contact Number:");
		String contact= sc.nextLine();
		System.out.println("Enter Student Id:");
		String studentId = sc.nextLine();
		System.out.println("Enter Department:");
		String dept = sc.nextLine();
		System.out.println("Enter Course Name:");
		String course = sc.nextLine();
		System.out.println("Enter Course Fee:");
		double fee = sc.nextDouble();
		
		Student student = new Student(studentId, dept, course);
		student.setAge(age);
		student.setName(name);
		student.setContactNumber(contact);
		
		StudentService service = new StudentService();
		double finalfee = service.calculateDiscountedFee(dept, fee);
		
		double discount = fee - finalfee;
		
		System.out.println("\n--- Student Details ---");
        student.displayStudentdetails();
        System.out.println("Original Fee: " + fee);
        System.out.println("Discount Applied: " + discount);
        System.out.println("Final Payable Fee: " + finalfee);

        sc.close();
		
	}

}
