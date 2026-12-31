package com.main;

import java.util.List;

import com.controller.ProductController;
import com.entity.Product;

public class MainClass {
	public static void main(String[] args) {
		Product p = new Product("Iphone", "Apple", "Electronics", 158000.0, 10, "256gb pro", "Indiaan", 6, true);

		ProductController pc = new ProductController();

		// Inserted
		// pc.inserted(p);

		// Update
		// pc.update(p, 4);

		// Delete
		// pc.delete(4);

		// GetById
//		 Product fetchProduct = pc.getProductById(1);
//		 
//		 if (fetchProduct != null) {
//			System.out.println(fetchProduct);
//		}else {
//			System.out.println("Product not found");
//		}

		// fetchAllData

		List<Product> list = pc.getAllData();
		
		for (Product product : list) {
			System.out.println(product);
		}

	}
}
