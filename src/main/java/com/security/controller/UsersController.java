package com.security.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.security.model.Users;
import com.security.repository.UsersRepository;
import com.security.service.UsersService;

@RestController
public class UsersController {

	@Autowired
	UsersService service;
	
	@GetMapping("/hello")
	public String hello() {
		return "hello";
	}
	
	@GetMapping("/newello")
	public String helloo() {
		return "hello";
	}
	
	
	@PostMapping("/login")
	public String loginUser(@RequestBody Users users) {
		return service.verify(users);
	}
	
	@PostMapping(value = "/saveUser")
	public ResponseEntity<?> saveUser(@RequestBody Users users){
		System.out.println("[DEBUG] saveUser called with: " + users.getRoles());
		if (users == null || users.getUsername() == null || users.getPassword() == null) {
			return ResponseEntity.badRequest().body("Request body with username and password is required");
		}

		try {
			Users newUser = service.saveUsers(users);
			return new ResponseEntity<Users>(newUser, HttpStatus.CREATED);
		} catch (Exception ex) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to save user: " + ex.getMessage());
		}
	}
}
