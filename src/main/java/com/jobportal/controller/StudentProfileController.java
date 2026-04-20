package com.jobportal.controller;

import com.jobportal.entity.StudentProfile;
import com.jobportal.service.StudentProfileService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/student-profile")
public class StudentProfileController {

    private final StudentProfileService studentProfileService;

    public StudentProfileController(StudentProfileService studentProfileService) {
        this.studentProfileService = studentProfileService;
    }

    @GetMapping("/{userId}")
    public String viewProfile(@PathVariable("userId") Long userId, Model model) {
        try {
            model.addAttribute("profile", studentProfileService.getProfileByUserId(userId));
        } catch (RuntimeException e) {
            // Provide a blank template if it hasn't been created yet
            model.addAttribute("profile", new StudentProfile());
        }
        return "dashboard/student_profile";
    }

    @PostMapping("/update")
    public String createOrUpdateProfile(@ModelAttribute("profile") StudentProfile profile) {
        studentProfileService.createOrUpdateProfile(profile);
        return "redirect:/student-profile/" + profile.getUser().getId();
    }
}
