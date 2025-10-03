package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.global.GlobalData;
import com.example.demo.service.CategoryService;
import com.example.demo.service.ProductService;

@Controller
public class ShopController {


	@Autowired
	private CategoryService cservice;
	
	@Autowired
	private ProductService pservice;
	
	@RequestMapping("/shop")
	public String Shop(Model model)
	{
		model.addAttribute("categories" , cservice.dispCategory());
		model.addAttribute("products", pservice.getAllProduct());
		model.addAttribute("cartCount", GlobalData.cart.size());
		
		return "shop";
	}
	
	@RequestMapping("/shop/category/{id}")
	public String ShopByCategory(@PathVariable int id, Model model)
	{
		model.addAttribute("categories" , cservice.dispCategory());
		model.addAttribute("products", pservice.getAllProductByCategoryId(id));
		model.addAttribute("cartCount", GlobalData.cart.size());
		return "shop";
	}
	
	@RequestMapping("/shop/viewproduct/{p_Id}")
	public String viewProduct(@PathVariable int p_Id, Model model)
	{
		model.addAttribute("product", pservice.updateProductById(p_Id).get());
		model.addAttribute("cartCount", GlobalData.cart.size());
		return "viewProduct";
	}
}
