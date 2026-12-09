package com.jsp.Spring_Security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.jsp.Spring_Security.entiy.UserInfo;
import com.jsp.Spring_Security.repository.UserRepo;

@Service
public class MyUserDetails implements UserDetailsService {

	@Autowired
	UserRepo repo;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		UserInfo u=repo.findByusername(username);
		return User.builder()
				.username(u.getUsername())
				.password(u.getPassword())
				.roles(u.getRole())
				.build();
	}

}
