package com.example.CustomerFeedback.controller;

import com.example.CustomerFeedback.dto.LoginDTO;
import com.example.CustomerFeedback.dto.UserRegistrationDTO;
import com.example.CustomerFeedback.entity.User;
import com.example.CustomerFeedback.service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@AllArgsConstructor
public class AuthController {

    private final UserService userService;

    @GetMapping("/")
    public String root(HttpSession session) {
        if (session.getAttribute("loggedInUser") != null) {
            return "redirect:/feedback";
        }
        return "redirect:/login";
    }

    @GetMapping("/register")
    public String showRegisterPage(@RequestParam(required = false) String error, Model model) {
        if (error != null) {
            model.addAttribute("error", error);
        }
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String email,
                           @RequestParam String password,
                           @RequestParam String confirmPassword) {
        try {
            UserRegistrationDTO dto = new UserRegistrationDTO(username, email, password, confirmPassword);
            userService.register(dto);
            return "redirect:/login?success=Account created successfully. Please login.";
        } catch (Exception e) {
            return "redirect:/register?error=" + e.getMessage();
        }
    }

    @GetMapping("/login")
    public String showLoginPage(@RequestParam(required = false) String error,
                                @RequestParam(required = false) String success,
                                Model model) {
        if (error != null) model.addAttribute("error", error);
        if (success != null) model.addAttribute("success", success);
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session) {
        try {
            LoginDTO dto = new LoginDTO(username, password);
            User user = userService.login(dto);
            session.setAttribute("loggedInUser", user.getUsername());
            if ("ADMIN".equals(user.getRole())) {
                return "redirect:/admin/feedback";
            }
            return "redirect:/feedback";
        } catch (Exception e) {
            return "redirect:/login?error=" + e.getMessage();
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
