package com.tka.controller;

import java.util.List;

import com.tka.entity.Student;
import com.tka.service.StudentService;

public class StudentController {

	StudentService stu = new StudentService();

	// Insert student
	public String insert(Student s) {

		return stu.insertData(s);
	}

	// Get student by id
	public Student getStudent(int id) {

		return stu.getStudent(id);
	}

	// Get all student
	public List<Student> getAllStudents() {

		return stu.getAllStudents();
	}

	// Update stuedent
	public String update(Student s) {

		return stu.updateData(s);
	}

	// Delete
	public String delete(int id) {

		return stu.deleteData(id);
	}
}