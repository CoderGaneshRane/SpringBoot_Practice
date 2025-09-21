package com.example.demo.utility;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Product")
public class DemoUtility {

	@Id
	private int productId;
	private String name;
	private double price;
	
	public DemoUtility() {
	}

	public DemoUtility(int productId, String name, double price) {
		super();
		this.productId = productId;
		this.name = name;
		this.price = price;
	}

	public int getProductId() {
		return productId;
	}


	public void setProductId(int productId) {
		this.productId = productId;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public double getPrice() {
		return price;
	}

	@Override
	public String toString() {
		return "DemoUtility [productId=" + productId + ", name=" + name + ", price=" + price + "]";
	}

	public void setPrice(double price) {
		this.price = price;
	}
	
}
