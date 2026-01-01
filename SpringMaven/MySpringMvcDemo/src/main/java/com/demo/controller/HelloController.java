package com.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HelloController {
	
	@GetMapping("/hello")
		public String sayHello() {
			return "hello";
		}
	
	@GetMapping("/welcome")
	public ModelAndView sayWelcome() {
		String msg= "This is the welcome message from controller";
		return new ModelAndView("welcome", "message", msg);
		
		
	}
	
	@GetMapping("/test")
	public String testdata(Model m) {
		m.addAttribute("name", "Patil");
		m.addAttribute("address", "Pune" );
		return "testdata";
	}

}
