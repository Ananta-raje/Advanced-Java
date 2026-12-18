package com.service;

import com.dao.StudentDao;
import com.pojo.Student;

public class StudentService {

	StudentDao d = new StudentDao();

	public void insert(Student std) throws Exception {

		d.insertData(std);
	}

	public void update(Student std) throws Exception {

		d.updateStudent(std);
	}
	
	
	public void delete(int id) throws Exception {
		
		d.deleteStudent(id);
	}
	
	public void read(int id) throws Exception {
		d.readStudent(id);
	}
}
