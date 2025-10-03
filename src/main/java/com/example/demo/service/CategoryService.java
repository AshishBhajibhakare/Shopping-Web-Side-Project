package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Category;
import com.example.demo.repository.CategoryRepository;

@Service
public class CategoryService {

	@Autowired
	private CategoryRepository crepo;
	
	public void addCategory(Category category)
	{
		crepo.save(category);		
	}
	
	public List<Category>dispCategory()
	{
		return crepo.findAll();
	}
	public void delCategoryById(int id)
	{
		crepo.deleteById(id);
	}
	public Optional<Category>updateCategoryById(int id)
	{
		return crepo.findById(id);
	}
	
}
