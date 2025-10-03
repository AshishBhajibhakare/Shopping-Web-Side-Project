package com.example.demo.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.dto.UserDTO;
import com.example.demo.model.User;
import com.example.demo.service.UserService;

@Controller
public class UserControlle {

	@Autowired
	private UserService uservice;
	
	
	
	@RequestMapping("/admin/users")
	public String userList(Model model)
	{
		model.addAttribute("userdata" , uservice.dispUsers());
		return "users";
	}
	
	
	@RequestMapping("/register")
	public String getRegistration()
	{
		return "registerAdmin";
	}
	
	@RequestMapping("/registerA")
	public String saveUser(@ModelAttribute("user") UserDTO userDTO, Model model)
	{
		//userDTO.setRole("USER");
		userDTO.setRole("ADMIN");
		uservice.Save(userDTO);
		model.addAttribute("message", "Registered Successfully");
		return "registerAdmin";
	}
	
	@RequestMapping("/admin/registration/delete/{id}")
	public String deleteUser(@PathVariable int id)
	{
		uservice.deleteUserById(id);
		return "redirect:/admin/users";
	}
	
	@RequestMapping("/admin/registration/update/{id}")
	public String updateUser(@PathVariable int id, Model model)
	{
		Optional<User> user=uservice.updateUserById(id);
		if(user.isPresent())
		{
			model.addAttribute("user", user.get());
			return "UpdateUser";
		}
		else
			return "404";
	}
	
	@RequestMapping("/updateuser")
	public String UpadatU()
	{
		return "Users";
	}
	
	@PostMapping("/registeru")
	public String registerUser(@ModelAttribute("user") UserDTO userDTO, Model model) {
	    User user = new User();
	    user.setFullname(userDTO.getFullname());
	    user.setEmail(userDTO.getEmail());
	    user.setPassword(userDTO.getPassword());
	    user.setConfirm_password(userDTO.getConfirm_password());
	    user.setPhone(userDTO.getPhone());
	    user.setGender(userDTO.getGender());
	    user.setAddress(userDTO.getAddress());
	    user.setRole("USER"); // default role
	    
	    uservice.Save(user);
	    model.addAttribute("message", "User registered successfully!");
	    return "ragistrationUser";
	}


	
	@RequestMapping("/admin/registation/user")
	public String saveUser1(@ModelAttribute("user") UserDTO userDTO, Model model)
	{
		//userDTO.setRole("USER");
		userDTO.setRole("ADMIN");
		uservice.Save(userDTO);
		model.addAttribute("message", "Registered Successfully");
		return "ragistrationUser";
	}
	
	
	
	
	
}





