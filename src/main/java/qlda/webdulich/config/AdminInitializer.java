package qlda.webdulich.config;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import qlda.webdulich.models.Role;
import qlda.webdulich.models.User;
import qlda.webdulich.repositories.UserRepository;

@Component
@RequiredArgsConstructor
public class AdminInitializer {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostConstruct
    public void initAdmin() {
        String adminEmail = "admin@gmail.com";

        if (userRepository.findByEmail(adminEmail).isEmpty()) {
            User admin = User.builder()
                    .username("admin")
                    .email(adminEmail)
                    .passwordHash(passwordEncoder.encode("123456")) // mã hóa mật khẩu
                    .role(Role.ADMIN)
                    .status(true)
                    .build();

            userRepository.save(admin);
            System.out.println("Admin mặc định đã được tạo: " + adminEmail + " / 123456");
        } else {
            System.out.println("ℹAdmin đã tồn tại, bỏ qua khởi tạo.");
        }
    }
}
