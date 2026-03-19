package com.example.login.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.login.entity.User;
import com.example.login.service.AuthService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class AuthController {
	
	private AuthService authService;

	public AuthController(AuthService authService) {
		this.authService = authService;
	}
	
	@PostMapping("/auth/login")
	public Map<String, String> login(@RequestBody Map<String, String> request){
		String username = request.get("username");
		String password = request.get("password");
		
		User authenticatedUser = authService.authenticate(username, password);
		
		
		Map<String, String> response = new HashMap<>();
		response.put("username", authenticatedUser.getUsername());
		response.put("successMessage", "Login successfull!");
		
		return response;
	}
	
}
