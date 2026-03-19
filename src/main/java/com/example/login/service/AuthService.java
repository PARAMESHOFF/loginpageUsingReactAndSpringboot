package com.example.login.service;

import org.springframework.stereotype.Service;

import com.example.login.entity.User;
import com.example.login.repository.UserRepo;

@Service
public class AuthService {

	private UserRepo userRepo;

	public AuthService(UserRepo userRepo) {
		super();
		this.userRepo = userRepo;
	}

	
	public User authenticate(String username, String password) {
		User user = userRepo.findByUsername(username);
		
		if(user == null ) {
			throw new RuntimeException("Invalid Credentials!");
		}
		
		return user;
	}
	
}
