package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.global.GlobalData;
import com.example.demo.model.Category;
import com.example.demo.model.CheckOut;
import com.example.demo.model.Product;
import com.example.demo.service.CheckOutService;

@Controller
public class CheckOutController {

	@Autowired
	private CheckOutService coservice;
	
	//@RequestMapping("/checkout")
	//public String checkOut(Model model)
//	{
	//	model.addAttribute("total" , GlobalData.cart.stream().mapToDouble(Product::getPrice).sum());
	  //  return "checkOut";
	//}
	
	@RequestMapping("/checkout")
	public String CheckOutadd(Model model)
	{
			model.addAttribute("total" , GlobalData.cart.stream().mapToDouble(Product::getPrice).sum());
		model.addAttribute("checkout", new CheckOut());
		return "checkOut";
	}
	
	@RequestMapping("/checkout/Save")
	public String saveChackOut(@ModelAttribute("checkout") CheckOut checkout)
	{
		coservice.saveInfo(checkout);
		return "redirect:/";
	}
}
