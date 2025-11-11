package qlda.webdulich.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import qlda.webdulich.models.User;
import qlda.webdulich.services.UserService;

import java.security.Principal;

@Controller
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserWebController {

    private final UserService userService;

    // Trang profile
    @GetMapping("/profile")
    public String profilePage(Model model, Principal principal) {
        if (principal == null) return "redirect:/login";

        User currentUser = userService.findByEmail(principal.getName());
        model.addAttribute("user", currentUser);
        return "profile"; // -> profile
    }

    // Xử lý cập nhật profile
    @PostMapping("/profile")
    public String updateProfile(@ModelAttribute("user") User userForm, Principal principal, Model model) {
        if (principal == null) return "redirect:/login";

        User currentUser = userService.findByEmail(principal.getName());

        // Cập nhật thông tin (không cập nhật password nếu không có field password)
        currentUser.setUsername(userForm.getUsername());
        currentUser.setAvatarUrl(userForm.getAvatarUrl());
        currentUser.setEmail(userForm.getEmail());
        // nếu muốn cập nhật password, bạn cần thêm logic encode

        userService.saveUser(currentUser);

        model.addAttribute("user", currentUser);
        model.addAttribute("success", "Cập nhật thông tin thành công!");
        return "profile";
    }
}
