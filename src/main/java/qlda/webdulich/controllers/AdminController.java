package qlda.webdulich.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @PreAuthorize("hasRole('ADMIN')") // Chỉ ADMIN được phép vào
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("pageTitle", "Bảng điều khiển Admin");
        model.addAttribute("welcomeMessage", "Xin chào, quản trị viên!");
        return "admin/dashboard"; // nên để trong thư mục admin/
    }
    @GetMapping("/login")
    public String login() {
        return "admin/login";
    }
}
