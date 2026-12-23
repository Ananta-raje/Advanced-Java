package com.tka;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class StudentLogin extends HttpServlet {
	String url = "jdbc:mysql://localhost:3306/student_db2";
	String username = System.getenv("DB_USERNAME");
	String dbPassword = System.getenv("DB_PASSWORD");

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String email = req.getParameter("email");
		String stuPassword = req.getParameter("password");

		PrintWriter out = resp.getWriter();

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			try (Connection c = DriverManager.getConnection(url, username, dbPassword);
					PreparedStatement ps = c
							.prepareStatement("Select * from students where email = ? and password = ?")) {

				ps.setString(1, email);
				ps.setString(2, stuPassword);

				ResultSet resultSet = ps.executeQuery();

				if (resultSet.next()) {
					out.println("Login successful!");
//					RequestDispatcher rd = req.getRequestDispatcher("login.html");
//					rd.forward(req, resp);
				} else {
					out.println("Login failed!");
				}
				
				resultSet.close();
			}

		} catch (Exception e) {
			e.printStackTrace();
			out.println("Something went wrong!");
		}
	}
}
