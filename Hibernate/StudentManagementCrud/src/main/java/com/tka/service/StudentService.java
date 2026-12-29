package com.tka.service;

import java.util.List;

import com.tka.dao.StudentDao;
import com.tka.entity.Student;

public class StudentService {

	StudentDao dao = new StudentDao();

	public String insertData(Student s) {

		return dao.insertStudent(s);
	}

	public Student getStudent(int id) {

		return dao.getStudentById(id);
	}

	public List<Student> getAllStudents() {

		return dao.getAllStudents();
	}

	public String updateData(Student s) {

		return dao.updateStudent(s);
	}

	public String deleteData(int id) {

		return dao.deleteStudent(id);
	}
}