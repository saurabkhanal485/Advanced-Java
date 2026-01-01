package com.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class HelloController {
	@GetMapping("/Hello")
	
	public String sayHello() {
		return "Hello World!!";
		
	}
	
	@GetMapping("/Welcome")
		public ResponseEntity<String> sayWelcome(){
			return ResponseEntity.ok("welcome to RestWebService");
		}
			
		}
	
	
	
	


