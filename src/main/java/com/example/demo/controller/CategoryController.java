package com.example.demo.controller;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.model.Category;
import com.example.demo.service.CategoryService;


@Controller
public class CategoryController {

	@Autowired
	private CategoryService cservice;
	
	@RequestMapping("/admin/categories")
	public String getCategaries(Model model)
	{
		model.addAttribute("categories", cservice.dispCategory());
		return "categories";
	}
	
	@RequestMapping("/admin/categories/add")
	public String AddCategory(Model model)
	{
		model.addAttribute("category", new Category());
		return "addCategory";
	}
	
	@RequestMapping("/admin/categories/Save")
	public String saveCategory(@ModelAttribute("category") Category category)
	{
		cservice.addCategory(category);
		return "redirect:/admin/categories";
	}
	
	//delete category
	@RequestMapping("/admin/categories/delete/{id}")
	public String delCategory(@PathVariable int id)
	{
		cservice.delCategoryById(id);
		return "redirect:/admin/categories";
	}
	
	@RequestMapping("/admin/categories/update/{id}")
	public String updateCategory(@PathVariable int id, Model model)
	{
		Optional<Category> category=cservice.updateCategoryById(id);
		if(category.isPresent())
		{
			model.addAttribute("category", category.get());
			return "addcategory";
		}
		else
			return "404";
	}
}
