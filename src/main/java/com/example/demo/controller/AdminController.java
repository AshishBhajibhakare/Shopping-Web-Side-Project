package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class AdminController {

	@RequestMapping("/admin")
	public String AdminHome()
	{
		return "adminHome";
	}
	
	
	
	@RequestMapping("/loginAdmin")
	public String AddminLogin()
	{
		return "Login";
	}
}
