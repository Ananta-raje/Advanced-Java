package com.controller;

import com.pojo.Student;
import com.service.StudentService;

public class StudentController {

	StudentService s = new StudentService();

	public void insert(Student std) throws Exception {

		s.insert(std);
	}

	public void update(Student std) throws Exception {

		s.update(std);
	}
	
	
	public void delete(int id) throws Exception {
		s.delete(id);
	}
	
	public void read(int id) throws Exception {
		s.read(id);
	}
}
