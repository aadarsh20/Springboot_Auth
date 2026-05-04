package com.security.model;

//import java.awt.List;
import java.util.ArrayList;
import java.util.Collection;
//import java.util.Collection;
import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;

//import org.hibernate.mapping.Collection;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class UserPrincipal implements UserDetails{

    private String username; // Changed from 'name' to 'email' for clarity
    private String password;
    private List<GrantedAuthority> authorities;
    
    Users users=null;
    
    public UserPrincipal(Users users) {
		// TODO Auto-generated constructor stub
    	this.users=users;
	}
	

	@Override
	public String getPassword() {
		// TODO Auto-generated method stub
		return users.getPassword();
	}

	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return users.getUsername();
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// Populate authorities from Users.roles (comma-separated) if not already set
		return authorities;
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	public boolean isEnabled() {
		return true;
	}

}
