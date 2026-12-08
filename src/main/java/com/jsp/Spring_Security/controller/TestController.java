package com.jsp.Spring_Security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

	@GetMapping("/wel")
	public String welcome() {
		return "welcome to spring security";
	}
	
	@GetMapping("/insert")
	public String isert() {
		return "insert the data";
	}
}

