package com.controller;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.entity.Product;
import com.util.HibernateUtil;

public class ProductController {
	public String inserted(Product p) {

		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session = sf.openSession();

		Transaction tr = session.beginTransaction();

		session.persist(p);

		tr.commit();
		session.close();
		return "Inserted";
	}

	public String update(Product p, int id) {

		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session session = sf.openSession();

		Transaction tr = session.beginTransaction();

		Product newProduct = session.get(Product.class, id);

		if (newProduct != null) {

			newProduct.setProductName(p.getProductName());
			newProduct.setBrand(p.getBrand());
			newProduct.setCategory(p.getCategory());
			newProduct.setPrice(p.getPrice());
			newProduct.setQuantity(p.getQuantity());
			newProduct.setDescription(p.getDescription());
			newProduct.setManufacturer(p.getManufacturer());
			newProduct.setWarranty(p.getWarranty());
			newProduct.setAvailability(p.isAvailability());

			tr.commit();

			session.close();

			return "Updated Successfully";
		}

		tr.rollback();

		session.close();

		return "Product Not Found";
	}

	public String delete(int id) {
		SessionFactory sf = HibernateUtil.getSessionFactory();

		Session session = sf.openSession();

		Transaction tr = session.beginTransaction();

		Product p = session.get(Product.class, id);

		if (p != null) {
			session.remove(p);
			tr.commit();
			session.close();

			return "Product deleted successfully";
		}

		tr.rollback();
		session.close();
		return "Product not found";
	}

	public Product getProductById(int id) {
		SessionFactory sf = HibernateUtil.getSessionFactory();

		Session session = sf.openSession();

		Transaction tr = session.beginTransaction();

		Product p = session.get(Product.class, id);

		tr.commit();
		session.close();

		return p;

	}

	public List<Product> getAllData() {

		Session session = HibernateUtil.getSessionFactory().openSession();

		try {

			String hqlQuery = "FROM Product";

			Query<Product> query = session.createQuery(hqlQuery, Product.class);

			List<Product> list = query.getResultList();

			return list;

		} finally {

			session.close();
		}
	}
}
