package com.tka;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class StudentRegister extends HttpServlet {

	String url = "jdbc:mysql://localhost:3306/student_db2";
	String username = System.getenv("DB_USERNAME");
	String dbPassword = System.getenv("DB_PASSWORD");

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String stuPassword = req.getParameter("password");
		String mobNo = req.getParameter("mobile");
		String gender = req.getParameter("gender");
		String courses = req.getParameter("course");
		String address = req.getParameter("address");

//print on UI
		PrintWriter out = resp.getWriter();
//	out.println(name);
//	out.println(email);
//	out.println(password);
//	out.println(mobNo);
//	out.println(gender);
//	out.println(courses);
//	out.println(address);

//print on console
//System.out.println(name);
//System.out.println(email);
//System.out.println(password);
//System.out.println(mobNo);
//System.out.println(gender);
//System.out.println(courses);
//System.out.println(address);

		// Store in database

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			try (Connection c = DriverManager.getConnection(url, username, dbPassword);
					PreparedStatement ps = c.prepareStatement(
							"INSERT INTO students (name, email, password, mobile, gender, course, address) "
									+ "VALUES (?, ?, ?, ?, ?, ?, ?)")) {

				ps.setString(1, name);
				ps.setString(2, email);
				ps.setString(3, stuPassword);
				ps.setString(4, mobNo);
				ps.setString(5, gender);
				ps.setString(6, courses);
				ps.setString(7, address);

				int result = ps.executeUpdate();

				if (result > 0) {
					out.println("Registration successful!");
		          RequestDispatcher rd =  req.getRequestDispatcher("login.html");
		          rd.forward(req, resp);
				} else {
					out.println("Registration failed!");
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			out.println("Something went wrong!");
		}
	}
}
