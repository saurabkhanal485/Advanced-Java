package com.demo.Controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.demo.Service.LoginService;
import com.demo.beans.MyUser;

@Controller
@RequestMapping("/login")
public class LoginController {
	
	@Autowired
	LoginService lService;
	
	@GetMapping("/loginuser")
	public String showLoginForm() {
		return "loginpage";
	}
	
	@PostMapping("/validateUser")
	public ModelAndView validateUser(HttpSession session,@RequestParam("uname")String uname,@RequestParam("pass")String passwd)
	{
		MyUser user=lService.validateUser(uname,passwd);
		if(user!=null) {
			session.setAttribute("user", user);
			return new ModelAndView("redirect/Student/showProduct");
			
		}else {
			return new ModelAndView("loginpage","message","Invalid credentials");
			
		}
	}
	

}
