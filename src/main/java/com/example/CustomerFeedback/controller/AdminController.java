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
@RequestMapping("/admin")
@AllArgsConstructor
public class AdminController {

    private final FeedbackService feedbackService;
    private final UserService userService;

    private boolean isAdmin(HttpSession session) {
        String username = (String) session.getAttribute("loggedInUser");
        if (username == null) return false;
        User user = userService.findByUsername(username);
        return "ADMIN".equals(user.getRole());
    }

    @GetMapping("/feedback")
    public String getAllFeedback(HttpSession session, Model model) {
        if (!isAdmin(session)) return "redirect:/login";

        List<FeedbackDTO> feedbackList = feedbackService.getAllFeedback();
        model.addAttribute("feedbackList", feedbackList);
        return "admin";
    }

    @PostMapping("/feedback/edit")
    public String editFeedback(@RequestParam Long id, @RequestParam String content, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/login";

        feedbackService.adminEditFeedback(id, content);
        return "redirect:/admin/feedback";
    }

    @PostMapping("/feedback/delete")
    public String deleteFeedback(@RequestParam Long id, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/login";

        feedbackService.deleteFeedback(id);
        return "redirect:/admin/feedback";
    }
}
