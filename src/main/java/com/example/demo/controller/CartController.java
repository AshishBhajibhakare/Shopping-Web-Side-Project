package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.global.GlobalData;
import com.example.demo.model.Product;
import com.example.demo.service.CategoryService;
import com.example.demo.service.ProductService;


@Controller
public class CartController {

	@Autowired 
	private CategoryService cservice;
	
	@Autowired 
	private ProductService pservice;
	
	@RequestMapping("/viewproduct/addToCart{p_Id}")
	public String addToCart(@PathVariable int p_Id)
	{
		GlobalData.cart.add(pservice.updateProductById(p_Id).get());
		return "redirect:/shop";
	}
	
	@RequestMapping("/cart")
	public String cardGet(Model model)
	{
		model.addAttribute("cartCount" , GlobalData.cart.size());
		model.addAttribute("total" , GlobalData.cart.stream().mapToDouble(Product::getPrice).sum());
		model.addAttribute("cart" , GlobalData.cart);
		return "cart";
	}
	
	@RequestMapping("/cart/removeItem/{index}")
	public String removeItrm(@PathVariable int index)
	{
		GlobalData.cart.remove(index);
		return "redirect:/cart";
	}
	
	
	
	
}
