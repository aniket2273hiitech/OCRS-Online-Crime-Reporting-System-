package com.example.crimereporting.controller;

import com.example.crimereporting.entity.Complaint;
import com.example.crimereporting.entity.Feedback;
import com.example.crimereporting.entity.User;
import com.example.crimereporting.service.ComplaintService;
import com.example.crimereporting.service.FeedbackService;
import com.example.crimereporting.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/user")
public class ComplaintController {

    @Autowired
    private ComplaintService complaintService;

    @Autowired
    private FeedbackService feedbackService;

    @Autowired
    private UserService userService;

    // ✅ Show File Complaint Form
    @GetMapping("/file-complaint")
    public String showComplaintForm(Model model, Principal principal) {
        model.addAttribute("complaint", new Complaint());

        // ✅ Pass logged-in user for Thymeleaf ${user.name}
        User user = userService.findByEmail(principal.getName()).orElse(null);
        model.addAttribute("user", user);

        return "file-complaint";
    }

    // ✅ Submit complaint
    @PostMapping("/file-complaint")
    public String fileComplaint(@ModelAttribute Complaint complaint, Principal principal) {
        User user = userService.findByEmail(principal.getName()).orElse(null);
        if (user != null) {
            complaintService.fileComplaint(complaint, user);
        }
        return "redirect:/user/dashboard?success";
    }

    // ✅ View user complaints
    @GetMapping("/view-complaints")
    public String viewComplaints(Model model, Principal principal) {
        User user = userService.findByEmail(principal.getName()).orElse(null);
        if (user != null) {
            List<Complaint> complaints = complaintService.getComplaintsByUser(user);
            model.addAttribute("complaints", complaints);
            model.addAttribute("user", user); // ✅ for name display if needed
        }
        return "view-complaints";
    }

    // ✅ Feedback form
    @GetMapping("/feedback/{id}")
    public String feedbackForm(@PathVariable Long id, Model model, Principal principal) {
        model.addAttribute("feedback", new Feedback());
        model.addAttribute("complaintId", id);

        User user = userService.findByEmail(principal.getName()).orElse(null);
        model.addAttribute("user", user);

        return "feedback";
    }

    // ✅ Submit feedback
    @PostMapping("/feedback/{id}")
    public String submitFeedback(@PathVariable Long id, @ModelAttribute Feedback feedback) {
        Complaint complaint = complaintService.getComplaintById(id);
        if (complaint != null) {
            feedbackService.addFeedback(feedback, complaint);
        }
        return "redirect:/user/view-complaints";
    }
}
