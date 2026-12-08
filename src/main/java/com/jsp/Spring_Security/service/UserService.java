package com.jsp.Spring_Security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jsp.Spring_Security.entiy.UserInfo;
import com.jsp.Spring_Security.repository.UserRepo;

@Service
public class UserService {
	@Autowired
	UserRepo repo;
	
	@Autowired
	PasswordEncoder pe;
	
	
	public UserInfo save(UserInfo u) {
		u.setPassword(pe.encode(u.getPassword()));
		return repo.save(u);
	}

}
