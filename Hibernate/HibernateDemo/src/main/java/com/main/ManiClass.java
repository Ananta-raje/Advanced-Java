package com.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.User;

public class ManiClass {

	public static void main(String[] args) {

		//Hibernate configuration
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		cfg.addAnnotatedClass(User.class);
		
		String username = System.getenv("DB_USERNAME");
		String password = System.getenv("DB_PASSWORD");

		cfg.setProperty("hibernate.connection.username", username);
		cfg.setProperty("hibernate.connection.password", password);

		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();
		Transaction tr = session.beginTransaction();
		
		User u = new User();
		u.setId(101); 
		u.setName("Ananta");
		u.setCity("Nanded");
		u.setAge(23);
				
		try {
			session.persist(u);
			tr.commit();
		} catch (Exception e) {
			tr.rollback();
			e.printStackTrace();
		}
		
		session.close();
		sf.close();

	}
}
