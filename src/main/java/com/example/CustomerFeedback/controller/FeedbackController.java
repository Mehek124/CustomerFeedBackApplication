package com.example.CustomerFeedback.controller;

import com.example.CustomerFeedback.dto.FeedbackDTO;
import com.example.CustomerFeedback.entity.User;
import com.example.CustomerFeedback.service.FeedbackService;
import com.example.CustomerFeedback.service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/feedback")
@AllArgsConstructor
public class FeedbackController {

    private final FeedbackService feedbackService;
    private final UserService userService;

    private User getLoggedInUser(HttpSession session) {
        String username = (String) session.getAttribute("loggedInUser");
        if (username == null) return null;
        return userService.findByUsername(username);
    }

    @GetMapping
    public String showDashboard(HttpSession session, Model model) {
        User user = getLoggedInUser(session);
        if (user == null) return "redirect:/login";

        List<FeedbackDTO> feedbackList = feedbackService.getFeedbackByUser(user);
        model.addAttribute("feedbackList", feedbackList);
        model.addAttribute("username", user.getUsername());
        return "dashboard";
    }

    @PostMapping("/add")
    public String addFeedback(@RequestParam String content, HttpSession session) {
        User user = getLoggedInUser(session);
        if (user == null) return "redirect:/login";

        feedbackService.addFeedback(content, user);
        return "redirect:/feedback";
    }

    @PostMapping("/edit")
    public String editFeedback(@RequestParam Long id, @RequestParam String content, HttpSession session) {
        User user = getLoggedInUser(session);
        if (user == null) return "redirect:/login";

        feedbackService.editFeedback(id, content, user);
        return "redirect:/feedback";
    }
}
