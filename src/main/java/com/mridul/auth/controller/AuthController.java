package com.mridul.auth.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mridul.auth.dto.AuthRequest;
import com.mridul.auth.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {
	@Autowired
	AuthService authService;
	
	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody AuthRequest authRequest) {
		return authService.login(authRequest);
	}
	
	@PostMapping("/register")
	public ResponseEntity<String> register(@RequestBody AuthRequest authRequest) {
		return authService.register(authRequest);
	}
	
}

