package com.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.entity.Product;

public class HibernateUtil {

	private static SessionFactory sf;
	static {

		Configuration cfg = new Configuration();

		cfg.configure();

		cfg.addAnnotatedClass(Product.class);

		String username = System.getenv("DB_USERNAME");
		String password = System.getenv("DB_PASSWORD");

		cfg.setProperty("hibernate.connection.username", username);
		cfg.setProperty("hibernate.connection.password", password);

		 sf = cfg.buildSessionFactory();
		
	}

	public static SessionFactory getSessionFactory() {
		return sf;
	}
}
