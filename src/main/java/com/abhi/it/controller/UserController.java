package com.abhi.it.controller;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.abhi.it.entity.UserRegistration;
import com.abhi.it.repo.UserRegistrationRepo;
import com.abhi.it.request.UserRegistrationRequest;

@Controller
public class UserController {
	@Autowired
	private UserRegistrationRepo userRepo;

	@GetMapping("/register")
	public String showRegisterPage(Model model) {
		model.addAttribute("user", new UserRegistrationRequest());
		return "register";
	}

	@PostMapping("/register")
	public String handleRegistration(@ModelAttribute("user") UserRegistrationRequest request, Model model) {

		System.out.println(request);

		UserRegistration user = new UserRegistration();
		BeanUtils.copyProperties(request, user);
		UserRegistration save = userRepo.save(user);
		model.addAttribute("msg", "save User");
		return "register";
	}
}
