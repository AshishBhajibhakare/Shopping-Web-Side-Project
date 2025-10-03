package com.example.demo.dto;

public class UserDTO {

	private String fullname;
	private String email;
	private String password;
	private String role;
	private String confirm_password;
	private long phone;
	private String gender;
	private String address;
	public UserDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	

	




	public UserDTO(String fullname, String email, String password, String role, String confirm_password, long phone,
			String gender, String address) {
		super();
		this.fullname = fullname;
		this.email = email;
		this.password = password;
		this.role = role;
		this.confirm_password = confirm_password;
		this.phone = phone;
		this.gender = gender;
		this.address = address;
	}









	public String getFullname() {
		return fullname;
	}
	public void setFullname(String fullname) {
		this.fullname = fullname;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	
	public String getPassword() {
		return password;
	}









	public void setPassword(String password) {
		this.password = password;
	}









	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	
	
	public String getConfirm_password() {
		return confirm_password;
	}


	public void setConfirm_password(String confirm_password) {
		this.confirm_password = confirm_password;
	}


	public long getPhone() {
		return phone;
	}
	public void setPhone(long phone) {
		this.phone = phone;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	
	
	
	
	
}
