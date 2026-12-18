package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.pojo.Student;

public class StudentDao {

	String url = "jdbc:mysql://localhost:3306/school";
	String username = System.getenv("DB_USERNAME");
	String password = System.getenv("DB_PASSWORD");

	public void insertData(Student std) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection c = DriverManager.getConnection(url, username, password);

		PreparedStatement ps = c.prepareStatement(
				"Insert into student (stuId, firstName, lastName, rollNo, city ) values(?, ?, ?, ?, ?)");

		ps.setInt(1, std.getStuId());

		ps.setString(2, std.getFirstName());
		ps.setString(3, std.getLastName());
		ps.setInt(4, std.getRollNo());
		ps.setString(5, std.getCity());

		int result = ps.executeUpdate();

		if (result > 0) {
			System.out.println("Stundent record inserted");
		} else {
			System.out.println("Student record not found");
		}

		c.close();

	}

	public void updateStudent(Student std) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection c = DriverManager.getConnection(url, username, password);

		PreparedStatement ps = c.prepareStatement(
				"Update student set stuId = ?, firstName = ?, lastName = ?, rollNo = ?, city = ? where stuId = ?");

		ps.setInt(1, std.getStuId());

		ps.setString(2, std.getFirstName());
		ps.setString(3, std.getLastName());
		ps.setInt(4, std.getRollNo());
		ps.setString(5, std.getCity());
		ps.setInt(6, std.getStuId());

		int result = ps.executeUpdate();

		if (result > 0) {
			System.out.println("Stundent record Updated");
		} else {
			System.out.println("Student record not found");
		}

		c.close();

	}

	public void deleteStudent(int id) throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection c = DriverManager.getConnection(url, username, password);

		PreparedStatement ps = c.prepareStatement("Delete from student where stuId =?");
		ps.setInt(1, id);

		int result = ps.executeUpdate();

		if (result > 0) {
			System.out.println("Student record deleted with given id : " + id);
		} else {
			System.out.println("Student record not deleted");
		}

		c.close();

	}

	public void readStudent(int id) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection c = DriverManager.getConnection(url, username, password);

		PreparedStatement ps = c.prepareStatement("Select * from student where stuId = ?");

		ps.setInt(1, id);

		ResultSet set = ps.executeQuery();

		while (set.next()) {

			System.out.println("Student id : " + set.getInt(1));
			System.out.println("First Name : " + set.getString(2));
			System.out.println("Last Name : " + set.getString(3));
			System.out.println("Roll No : " + set.getInt(4));
			System.out.println("City Name : " + set.getString(5));
		}

		c.close();

	}
}
