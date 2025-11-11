package qlda.webdulich.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AboutController {

    @GetMapping("/about")
    public String aboutPage(Model model) {
        model.addAttribute("pageTitle", "Giới thiệu Du Lịch TP.HCM");
        model.addAttribute("description", "Website này cung cấp thông tin đầy đủ về các địa điểm du lịch, ẩm thực, văn hóa, tin tức và mẹo du lịch tại TP. Hồ Chí Minh. Mục tiêu của chúng tôi là giúp du khách trải nghiệm TP.HCM một cách tiện lợi và thú vị nhất.");
        return "about"; // -> templates/about.html
    }
}
