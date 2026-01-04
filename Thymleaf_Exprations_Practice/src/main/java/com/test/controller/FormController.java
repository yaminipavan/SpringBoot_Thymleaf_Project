package com.test.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.test.entity.UserForm;

@Controller
public class FormController {

	@GetMapping("/get")
	public String getData(Model model) {
		
		UserForm userForm = new UserForm();
		model.addAttribute("userForm", userForm);
		
		List<String> listProfessions = Arrays.asList("Developer","Tester","Architect");
		model.addAttribute("listProfessions", listProfessions);
		
		return "Register-form";
	}
	
	@PostMapping("register/save")
	public String submitform(Model model,
							@ModelAttribute("userForm") UserForm userForm) {
		model.addAttribute("userForm", userForm);
		return "registration-success";
	}
}
