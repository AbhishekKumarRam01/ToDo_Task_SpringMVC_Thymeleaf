package com.abhi.it.controller;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.abhi.it.entity.UserRegistration;
import com.abhi.it.repo.UserRegistrationRepo;
import com.abhi.it.request.Login;
import com.abhi.it.request.UserRegistrationRequest;

import jakarta.validation.Valid;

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

	@GetMapping("/login")
	public String showLoginForm(Model model) {
		model.addAttribute("login", new Login());
		return "login";
	}

	// Process login form submission
	@PostMapping("/login")
	public String processLogin(@Valid @ModelAttribute("login") Login login, BindingResult bindingResult, Model model,
			RedirectAttributes redirectAttributes) {

		// Check for validation errors
		if (bindingResult.hasErrors()) {
			return "login";
		}

		boolean isAuthenticated = authenticateUser(login.getEmail(), login.getPassword());

		if (isAuthenticated) {
			redirectAttributes.addFlashAttribute("message", "Login successful!");
			return "redirect:/dashboard";
		} else {
			model.addAttribute("error", "Invalid email or password");
			return "login";
		}
	}

	private boolean authenticateUser(String email, String password) {
		// Replace with your actual authentication logic
		// Check against database, etc.
		return "admin@example.com".equals(email) && "password123".equals(password);
	}
}
