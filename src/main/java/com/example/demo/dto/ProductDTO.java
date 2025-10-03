package com.example.demo.dto;

import com.example.demo.model.Category;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class ProductDTO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long p_Id;
	private String name;
	private int categoryId;
	private double price;
	private double weight;
	private String p_ImgName;
	
	public long getP_Id() {
		return p_Id;
	}
	public void setP_Id(long p_Id) {
		this.p_Id = p_Id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public int getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public double getWeight() {
		return weight;
	}
	public void setWeight(double weight) {
		this.weight = weight;
	}
	public String getP_ImgName() {
		return p_ImgName;
	}
	public void setP_ImgName(String p_ImgName) {
		this.p_ImgName = p_ImgName;
	}
	
	
	
}
