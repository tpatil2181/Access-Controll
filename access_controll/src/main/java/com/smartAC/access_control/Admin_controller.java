package com.smartAC.access_control;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class Admin_controller {
	
	@GetMapping("/test")
	public String testProgram() {
		return "Access control Program run successfully";
	}
	
	
	@PostMapping("/create_user")
	public String createUser() {
		
		
		
		return "user created successfully";
		}
	
	
	
//	public void empIdGenerator() {}
	
	
	
	
	
	
	
	

}
