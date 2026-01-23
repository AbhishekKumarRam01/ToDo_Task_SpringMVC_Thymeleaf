package com.abhi.it.controller;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.abhi.it.entity.Task;
import com.abhi.it.entity.UserRegistration;
import com.abhi.it.repo.TaskRepo;
import com.abhi.it.repo.UserRegistrationRepo;
import com.abhi.it.request.Login;
import com.abhi.it.request.TaskRequest;
import com.abhi.it.request.UserRegistrationRequest;

import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {

    @Autowired
    private TaskRepo taskRepo;
    
    @Autowired
    private UserRegistrationRepo userRepo;

    // ========== REGISTRATION ==========
    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("user", new UserRegistrationRequest());
        return "register";  // register.html file
    }

    @PostMapping("/register")
    public String handleRegistration(@ModelAttribute("user") UserRegistrationRequest request, Model model) {
        UserRegistration user = new UserRegistration();
        BeanUtils.copyProperties(request, user);
        userRepo.save(user);
        model.addAttribute("msg", "User registered successfully!");
        return "register";
    }

    // ========== LOGIN ==========
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("login", new Login());
        return "login";  // login.html file
    }

    @PostMapping("/login")
    public String processLogin(@ModelAttribute Login login, Model model, HttpSession session) {
        String email = login.getEmail();
        String password = login.getPassword();
        
        UserRegistration user = userRepo.findByEmailAndPassword(email, password);
        
        if (user == null) {
            model.addAttribute("msg", "User not found! Please register.");
            
            // ✅ IMPORTANT: Add user object for register page
            model.addAttribute("user", new UserRegistrationRequest());
            return "register";  // Goes to register.html
        } 
        else {
            // ✅ Store user ID in session
            session.setAttribute("userId", user.getId());
            session.setAttribute("user", user);
            
            model.addAttribute("msg", "Login Successful!");
            model.addAttribute("user", user);
            
            // Redirect to task page
            return "redirect:/task";  // Goes to task.html
        }
    }

    // ========== TASK PAGE ==========
    @GetMapping("/task")
    public String showTaskPage(HttpSession session, Model model) {
        // Check if user is logged in
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }
        
        // Get user details
        UserRegistration user = userRepo.findById(userId).orElse(null);
        if (user != null) {
            model.addAttribute("user", user);
        }
        
        // Add task request for form
        model.addAttribute("taskRequest", new TaskRequest());
        
        return "task";  // task.html file
    }

    // ========== SAVE TASK ==========
    @PostMapping("/saveTask")
    public String saveTask(@ModelAttribute TaskRequest taskRequest, 
                         HttpSession session, 
                         Model model) {
        
        // Get logged-in user ID from session
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }
        
        // Find user from database
        UserRegistration user = userRepo.findById(userId).orElse(null);
        if (user == null) {
            model.addAttribute("msg", "User not found!");
            return "login";
        }
        
        // Create and save task
        Task task = new Task();
        task.setTask_name(taskRequest.getTaskname());
        task.setDate(taskRequest.getDate());
        task.setTime(taskRequest.getTime());
        task.setUserRegis(user);  // Set user relation
        
        taskRepo.save(task);
        
        model.addAttribute("msg", "Task saved successfully!");
        model.addAttribute("user", user);
        
        return "task";
    }

    // ========== VIEW TASKS ==========
    @GetMapping("/viewTask")
    public String viewAlltask(HttpSession session, Model model) {
        // ✅ Get user ID from session (Thread Safe)
        Integer userId = (Integer) session.getAttribute("userId");
        
        if (userId == null) {
            return "redirect:/login";  // ✅ Login check
        }
        
        // ✅ Get tasks for logged-in user
        List<Task> list = taskRepo.getAllTask(userId);
        
        // ✅ Get user details for display
        UserRegistration user = userRepo.findById(userId).orElse(null);
        
        // ✅ Add both to model
        model.addAttribute("list", list);
        model.addAttribute("user", user);  // ✅ IMPORTANT: User add kiya
        
        return "record";
    }

    // ========== LOGOUT ==========
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}