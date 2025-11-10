package com.example.crimereporting.controller;

import com.example.crimereporting.service.EmailService;
import com.example.crimereporting.entity.Complaint;
import com.example.crimereporting.entity.User;
import com.example.crimereporting.repository.ComplaintRepository;
import com.example.crimereporting.repository.UserRepository;
import com.example.crimereporting.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private EmailService emailService;

    @Autowired
    private ComplaintRepository complaintRepository;

    @Autowired
    private UserRepository userRepository;

    // ✅ User Dashboard
    @GetMapping("/dashboard")
    public String userDashboard(Model model, Authentication authentication) {
        String email = authentication.getName();
        User user = userRepository.findByEmail(email).orElse(null);

        if (user != null) {
            List<Complaint> complaints = complaintRepository.findByUser(user);
            model.addAttribute("complaints", complaints);
            model.addAttribute("user", user);
        }


        return "user-dashboard"; // templates/user-dashboard.html
    }

    // ✅ Complaint form
    @GetMapping("/complaint")
    public String complaintForm(Model model) {
        model.addAttribute("complaint", new Complaint());
        return "complaint-form"; // templates/complaint-form.html
    }

    @GetMapping("/view-complaint/{id}")
    public String viewComplaint(@PathVariable Long id, Model model) {
        Complaint complaint = complaintRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Complaint not found"));
        model.addAttribute("complaint", complaint);
        return "view-complaint-user";
    }

    @GetMapping("/user/file-complaint")
    public String fileComplaintPage(Model model) {
        model.addAttribute("complaint", new Complaint());
        return "user/file_complaint";
    }

    @GetMapping("/edit-profile")
    public String editProfilePage(Model model, Authentication authentication) {
        User user = userService.findByEmail(authentication.getName()).orElse(null);
        model.addAttribute("user", user);
        return "user/edit_profile";
    }

    @GetMapping("/feedback")
    public String feedbackPage() {
        return "user/feedback";
    }

    @PostMapping("/update-profile")
    public String updateProfile(@ModelAttribute("user") User updatedUser, Authentication authentication) {
        User user = userService.findByEmail(authentication.getName()).orElse(null);
        if (user != null) {
            user.setName(updatedUser.getName());
            user.setPhone(updatedUser.getPhone());
            userService.save(user);
        }
        return "redirect:/user/dashboard";
    }

    @PostMapping("/send-feedback")
    public String submitFeedback(@RequestParam String subject, @RequestParam String message, Authentication authentication) {
        // abhi ke liye sirf console me print karein (baad me DB me store kar skte ho)
        System.out.println("Feedback from: " + authentication.getName());
        System.out.println("Subject: " + subject);
        System.out.println("Message: " + message);

        return "redirect:/user/dashboard";
    }

    @GetMapping("/test")
    @ResponseBody
    public String test() {
        return "UserController working!";
    }

    @PostMapping("/complaint")
    public String submitComplaint(@ModelAttribute("complaint") Complaint complaint, Authentication authentication) {
        String email = authentication.getName();
        User user = userRepository.findByEmail(email).orElse(null);

        if (user != null) {
            complaint.setUser(user);
            complaint.setStatus("Pending");
            complaintRepository.save(complaint);

            // ✅ Send confirmation email
            String subject = "Complaint Submitted Successfully!";
            String text = "Hello " + user.getName() + ",\n\n"
                    + "Your complaint has been successfully submitted.\n"
                    + "Complaint Details:\n"
                    + "--------------------------------------\n"
                    + "Complaint ID: " + complaint.getId() + "\n"
                    + "Title: " + complaint.getTitle() + "\n"
                    + "Description: " + complaint.getDescription() + "\n"
                    + "Status: Pending\n\n"
                    + "We will get back to you soon.\n\n"
                    + "Regards,\nOnline Crime Reporting System Team";
            System.out.println("📨 Sending confirmation email to user...");
            emailService.sendEmail(user.getEmail(), subject, text);
        }

        return "redirect:/user/dashboard?submitted";
    }



}
