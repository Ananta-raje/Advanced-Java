package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.Table;

@Entity
@Table(name = "product")
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int productId;

	@Column(name = "product_name", nullable = false, length = 100)
	private String productName;

	@Column(name = "brand", length = 50)
	private String brand;

	@Column(name = "category", length = 50)
	private String category;

	@Column(name = "price")
	private double price;

	@Column(name = "quantity")
	private int quantity;

	@Column(name = "description", length = 255)
	private String description;

	@Column(name = "manufacturer", length = 100)
	private String manufacturer;

	@Column(name = "warranty")
	private int warranty;

	@Column(name = "availability")
	private boolean availability;

	// Default Constructor
	public Product() {
		super();
	}

	// Parameterized Constructor
	public Product(String productName, String brand, String category, double price, int quantity, String description,
			String manufacturer, int warranty, boolean availability) {

		this.productName = productName;
		this.brand = brand;
		this.category = category;
		this.price = price;
		this.quantity = quantity;
		this.description = description;
		this.manufacturer = manufacturer;
		this.warranty = warranty;
		this.availability = availability;
	}

	// Getters and Setters

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getManufacturer() {
		return manufacturer;
	}

	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}

	public int getWarranty() {
		return warranty;
	}

	public void setWarranty(int warranty) {
		this.warranty = warranty;
	}

	public boolean isAvailability() {
		return availability;
	}

	public void setAvailability(boolean availability) {
		this.availability = availability;
	}

	@Override
	public String toString() {
		return "Product [productId=" + productId + ", productName=" + productName + ", brand=" + brand + ", category="
				+ category + ", price=" + price + ", quantity=" + quantity + ", description=" + description
				+ ", manufacturer=" + manufacturer + ", warranty=" + warranty + ", availability=" + availability + "]";
	}
}