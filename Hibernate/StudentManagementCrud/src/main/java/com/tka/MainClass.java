package com.tka;

import java.util.List;

import com.tka.controller.StudentController;
import com.tka.entity.Student;
import com.tka.util.HibernateUtil;

public class MainClass {

	public static void main(String[] args) {

		StudentController sc = new StudentController();

//		// 1. Insert
//		Student s1 = new Student(3, "Akashy", "akashy@gmail.com", "Python Full Stack");
//
//		System.out.println("INSERT:");
//
//		System.out.println(sc.insert(s1));

//		// 2. Get student by id
//		System.out.println("\nGET STUDENT BY ID:");
//
//		Student s2 = sc.getStudent(2);
//
//		if (s2 != null) {
//			System.out.println(s2);
//		} else {
//			System.out.println("Student Not Found");
//		}
//
//		// 3. Get all students
//		System.out.println("\nGET ALL STUDENTS:");
//
//		List<Student> list = sc.getAllStudents();
//
//		if (list != null) {
//
//			for (Student s : list) {
//				System.out.println(s);
//			}
//		}
//
//		// 4. Update 
//		System.out.println("\nUPDATE:");
//
//		Student s3 = new Student(2, "Rahul Raj", "rahulraj@gmail.com", "Java Full Stack Developer");
//
//		System.out.println(sc.update(s3));
//
//		// 5. Delete
		System.out.println("\nDELETE:");

		System.out.println(sc.delete(2));

		// Close SessionFactory when application finishes
		HibernateUtil.getSessionFactory().close();
	}
}