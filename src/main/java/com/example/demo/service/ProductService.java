package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Category;
import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired 
	private ProductRepository prepo;
	
	public List<Product>getAllProduct()
	{
		return prepo.findAll();
	}
	
	public void addProduct(Product p)
	{
		prepo.save(p);
	}
	
	public void delProductById(int p_Id)
	{
		prepo.deleteById(p_Id);
	}
	
	public Optional<Product> updateProductById(int p_Id)
	{
		return prepo.findById(p_Id);
	}
	
	public List<Product>getAllProductByCategoryId(int p_Id)
	{
		return prepo.findAllByCategory_Id(p_Id);
	}
	
}
