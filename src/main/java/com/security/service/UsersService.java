package com.security.service;

import java.net.PasswordAuthentication;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.security.jwt.JwtService;
import com.security.model.Users;
import com.security.repository.UsersRepository;

@Service
public class UsersService {

	@Autowired
	public UsersRepository repository;
	
	@Autowired
	AuthenticationManager authenticationManager;
	
	@Autowired
	PasswordEncoder encoder;
	
	@Autowired
	JwtService jwtService;

	public Users saveUsers(Users users) {
		// TODO Auto-generated method stub
		users.setPassword(encoder.encode(users.getPassword()));
		return repository.save(users);
	}

	public String verify(Users users) {
		Authentication authentication=authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(users.getUsername(),users.getPassword()));
		if(authentication.isAuthenticated()) {
			return jwtService.generateToken(users.getUsername());
		}
		// TODO Auto-generated method stub
		throw new UsernameNotFoundException("not found");	
//		return "User not found";
	}
}
