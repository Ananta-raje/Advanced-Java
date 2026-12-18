package com.mainClass;

import java.util.Scanner;

import com.controller.StudentController;
import com.pojo.Student;

public class MainClass {
	public static void main(String[] args) throws Exception {

		Scanner sc = new Scanner(System.in);
//
//		System.out.print("Enter your ID :");
//		int id = sc.nextInt();
//
//		System.out.print("Enter your First Name : ");
//		String firstName = sc.next();
//
//		System.out.print("Enter your lastName: ");
//		String lastName = sc.next();
//
//		System.out.print("Enter your rollNo: ");
//		int rollNo = sc.nextInt();
//
//		System.out.print("Enter your city: ");
//		String city = sc.next();
//
//		Student std = new Student(id, firstName, lastName, rollNo, city);

		StudentController c = new StudentController();

		// create
		// c.insert(std);

		// update
		// c.update(std);

		// Delete
		// System.out.print("Enter your ID :");
		// int id = sc.nextInt();
		// c.delete(4);

		// Read or retrive Data
		 System.out.print("Enter ID: ");
		 int id = sc.nextInt();
		 c.read(id);
	}
}
