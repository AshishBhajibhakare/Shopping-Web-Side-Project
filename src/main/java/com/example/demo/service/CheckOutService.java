package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.CheckOut;
import com.example.demo.repository.CheckOutRepository;

@Service
public class CheckOutService {

	@Autowired 
	private CheckOutRepository corepo;
	
	public void saveInfo(CheckOut co)
	{
		corepo.save(co);
	}
}
