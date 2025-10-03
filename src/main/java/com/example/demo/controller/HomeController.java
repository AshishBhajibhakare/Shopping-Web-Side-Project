package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;



@Controller
public class HomeController {
	
	
	@RequestMapping("/")
	public String getAB_Shopping_Mall()
	{
		return "ab_Shopping_Mall";
	}
	
	@RequestMapping("/home")
	public String Home()
	{
		return "index";
	}
	
	@RequestMapping("/login")
	public String LoginPage()
	{
		return "Login";
	}
	
	@RequestMapping("/login/A")
	public String getAdmin()
	{
		return "LoginAdmin";
	}

	@RequestMapping("/user/index")
	public String getUser()
	{
		return "index";
	}
}
