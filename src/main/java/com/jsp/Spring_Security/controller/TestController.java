package com.jsp.Spring_Security.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.Spring_Security.entiy.UserInfo;
import com.jsp.Spring_Security.service.UserService;


@RestController
public class TestController {
	
	@Autowired
	UserService service;

	@GetMapping("/wel")
	public String welcome() {
		return "welcome to spring security";
	}
	
	@GetMapping("/insert")
	public String isert() {
		return "insert the data";
	}
	
	@PostMapping("/save")
	public UserInfo save(@RequestBody UserInfo u) {
		return service.save(u);
	}
	
	@GetMapping("/view")
	public String view() {
		return "Any One Can View";
	}
	
	@GetMapping("/modify")
	public String modify() {
		return "Only Authrozied Person Can ";
	}
}

