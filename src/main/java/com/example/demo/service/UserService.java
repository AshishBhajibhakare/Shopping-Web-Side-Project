package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.UserDTO;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository urepo;
	
	public User Save(UserDTO userDTO)
	{
		User user=new User(0, userDTO.getFullname(),userDTO.getEmail(),userDTO.getPassword(),userDTO.getRole(),
				userDTO.getConfirm_password(),userDTO.getPhone(),userDTO.getGender(),userDTO.getAddress());
		return urepo.save(user);
	}
	
	public User Save(User user) {
        // Optional: Add validation checks
        if (user.getEmail() == null || user.getEmail().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be null or empty");
        }

        // Optional: Set default role if null
        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("USER");
        }

        // Save to DB
        return urepo.save(user);
    }
	public List<User>dispUsers()
	{
		return urepo.findAll();	
	}
	
	public void deleteUserById(int id)
	{
		 urepo.deleteById(id);
	}
	
	public Optional<User>updateUserById(int id)
	{
		return urepo.findById(id);
	}

	
}
