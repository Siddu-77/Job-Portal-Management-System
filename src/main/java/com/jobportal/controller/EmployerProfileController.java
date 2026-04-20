package com.jobportal.controller;

import com.jobportal.entity.EmployerProfile;
import com.jobportal.service.EmployerProfileService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/employer-profile")
public class EmployerProfileController {

    private final EmployerProfileService employerProfileService;

    public EmployerProfileController(EmployerProfileService employerProfileService) {
        this.employerProfileService = employerProfileService;
    }

    @GetMapping("/{userId}")
    public String viewProfile(@PathVariable("userId") Long userId, Model model) {
        try {
            model.addAttribute("profile", employerProfileService.getProfileByUserId(userId));
        } catch (RuntimeException e) {
            // Provide a blank template if it hasn't been created yet
            model.addAttribute("profile", new EmployerProfile());
        }
        return "dashboard/employer_profile";
    }

    @PostMapping("/update")
    public String createOrUpdateProfile(@ModelAttribute("profile") EmployerProfile profile) {
        employerProfileService.createOrUpdateProfile(profile);
        return "redirect:/employer-profile/" + profile.getUser().getId();
    }
}
