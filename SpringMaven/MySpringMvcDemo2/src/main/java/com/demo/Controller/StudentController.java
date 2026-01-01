package com.demo.Controller;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.demo.Service.StudentService;
import com.demo.beans.MyUser;
import com.demo.beans.Student;





 
@Controller
@RequestMapping("/Student")
public class StudentController {
	@Autowired
	
	StudentService Sservice;
	
	@GetMapping("/ShowStudent")
	public ModelAndView getAllStudents(HttpSession session) {
		MyUser user=(MyUser)session.getAttribute("user");
		if(user!=null && user.getRole().equals("user")) {
		List<Student> slist=Sservice.getAllStudents();
		return new ModelAndView("ShowStudent","slist",slist);
		
	}else {
		return new ModelAndView("loginpage","message","pls provide credentials");
	}
		
	}
	
	@GetMapping("/addStudent")
	public String showStudentform(Model myModel) {
		myModel.addAttribute("s1",new Student());
		return "InsertStudent";
	}
	
	@PostMapping("/InsertStudent")
	public ModelAndView insertStudent(@ModelAttribute Student s) {
		System.out.println(s);
		boolean status=Sservice.addStudent(s);
		return new ModelAndView("redirect:/Student/ShowStudent");
		
	}
	
	@GetMapping("/editStudent/{id}")
	public ModelAndView editStudent(@PathVariable("id") int id) {
		Student s=Sservice.getById(id);
		if(s!=null) {
			return new ModelAndView("editStudent","stud",s);
			
		}else {
			return new ModelAndView("redirect:/Student/ShowStudent");
		}
	}
	
	@PostMapping("/updateStudent")
	public ModelAndView updateStudent(@ModelAttribute Student s) {
		System.out.println(s);
		boolean status=Sservice.updateStudent(s);
		return new ModelAndView("redirect:/Student/ShowStudent");
	}

}
