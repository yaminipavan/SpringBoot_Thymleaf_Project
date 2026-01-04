package com.test.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.test.entity.Student;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class ProjectController {

	@GetMapping("/hello")
	public String HelloWorld() {
		return "hello-world";
	}
	///////////////
	@GetMapping("/variable")
	public String variable_exp(Model model){
		
		Student s = new Student(1, "shiva", 76); 
		model.addAttribute("student", s);
		return "variable-exp";
	}
	/////////////////
	
	
	@GetMapping("/selection")
	public String selection_exp(Model model){
		
		Student s = new Student(1, "shiva", 76); 
		model.addAttribute("student", s);
		return "selection-exp";
	}
	///////////
	
	@GetMapping("/insert")
	public String msg_exp(Model model){
		
		Student s = new Student(1, "shiva", 76); 
		Student s1 = new Student(2, "raju", 88); 
		Student s2= new Student(3, "balu", 56); 
		
		List<Student> students = new ArrayList<>();
		students.add(s);
		students.add(s1);
		students.add(s2);
		model.addAttribute("students", students);
		
		
		return "thEach";
	}
	
	///////////////////////
	@GetMapping("/if_unless")
	public String ifExpresion(Model model) {
		
		Student s = new Student(1, "shiva", 76); 
		Student s1 = new Student(2, "raju", 88); 
		Student s2= new Student(3, "balu", 56); 
		
		List<Student> students = new ArrayList<>();
		students.add(s);
		students.add(s1);
		students.add(s2);
		model.addAttribute("students", students);
		
		return "if_exp";
		
	}
}
