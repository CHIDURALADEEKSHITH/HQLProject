package com.klef.hql;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="product_table")
public class Product {
	@Id // primary key = unique+not null
private int id;
	@Column(length =100,nullable=false)
private String category;
	@Column(length =100,nullable=false)
private String name;
	@Column(nullable =false)
private double cost;
	@Column(nullable =false)
private int stock;
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getCategory() {
	return category;
}
public void setCategory(String category) {
	this.category = category;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public double getCost() {
	return cost;
}
public void setCost(double cost) {
	this.cost = cost;
}
public int getStock() {
	return stock;
}
public void setStock(int stock) {
	this.stock = stock;
}
@Override
public String toString() {
	return "Product [id=" + id + ", category=" + category + ", name=" + name + ", cost=" + cost + ", stock=" + stock
			+ "]";
}
}
