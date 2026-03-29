package com.mridul.auth.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.mridul.auth.dto.AuthRequest;
import com.mridul.auth.entity.User;
import com.mridul.auth.repo.UserRepo;
import com.mridul.auth.security.JwtUtil;

@Service
public class AuthService {
	@Autowired
	AuthenticationManager authManager;
	
	@Autowired
	UserRepo userRepo;
	
	@Autowired
	JwtUtil jwtUtil;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	public ResponseEntity<String> login(@RequestBody AuthRequest authRequest) {
		System.out.println("login req came..."+ authRequest);
		
		try{
			Authentication auth = authManager.authenticate(
				new UsernamePasswordAuthenticationToken(authRequest.getUsername(), 
						authRequest.getPassword()));
		System.out.println("auth staus... "+ auth + " " + auth.isAuthenticated());
		
		if(auth.isAuthenticated()) {
			return new ResponseEntity<String>(jwtUtil.generateToken(authRequest), HttpStatus.ACCEPTED);
		}
		else {
			System.out.println("auth failed..." );
			return new ResponseEntity<String>("authentcation failed", HttpStatus.BAD_REQUEST);
		}
		}
		catch(Exception e) {
			System.out.println("auth failed..." + e);
			return new ResponseEntity<String>("authentcation failed", HttpStatus.BAD_REQUEST);
		}
	}

	public ResponseEntity<String> register(AuthRequest authRequest) {
		System.out.println("register req came,,, "+ authRequest);
		User user = new User(authRequest.getUsername(), passwordEncoder.encode(authRequest.getPassword()), "USER");
		try {
			userRepo.save(user);
			return new ResponseEntity<String>("user created..", HttpStatus.CREATED);
		}
		catch(Exception e) {
			return ResponseEntity.ok("exception occured");
		}
	}
}
