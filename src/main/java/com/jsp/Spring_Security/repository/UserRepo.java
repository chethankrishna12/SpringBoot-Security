package com.jsp.Spring_Security.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.Spring_Security.entiy.UserInfo;

public interface UserRepo extends JpaRepository<UserInfo, Integer> {
	UserInfo findByusername(UserInfo username);
}
