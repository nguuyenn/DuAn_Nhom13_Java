package qlda.webdulich.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import qlda.webdulich.models.Role;
import qlda.webdulich.models.User;
import qlda.webdulich.services.UserService;

import java.util.Optional;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder; // để mã hóa mật khẩu

    // Trang đăng nhập
    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }
    // Xử lý đăng nhập
    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        Model model) {
        Optional<User> userOpt = userService.getUserByEmail(email);
        if (userOpt.isPresent() && userOpt.get().getPasswordHash().equals(password)) {
            model.addAttribute("user", userOpt.get());
            return "redirect:/index"; // đăng nhập thành công về trang chủ
        } else {
            model.addAttribute("error", "Sai email hoặc mật khẩu!");
            return "login";
        }
    }

    // Trang đăng ký
    @GetMapping("/register")
    public String showRegisterPage() {
        return "register";
    }
    // Xử lý đăng ký
    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String email,
                           @RequestParam String password,
                           Model model) {
        if (userService.getUserByEmail(email).isPresent()) {
            model.addAttribute("error", "Email đã tồn tại!");
            return "register";
        }

        // Mã hóa mật khẩu trước khi lưu
        String encodedPassword = passwordEncoder.encode(password);
        User user = User.builder()
                .username(username)
                .email(email)
                .passwordHash(encodedPassword)
                .role(Role.USER)
                .status(true)
                .build();
        userService.saveUser(user);
        model.addAttribute("message", "Đăng ký thành công! Mời bạn đăng nhập.");
        return "redirect:/login";
    }
}
