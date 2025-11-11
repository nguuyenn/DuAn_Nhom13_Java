package qlda.webdulich.config;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Collection;

@Component
public class CustomSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication)
            throws IOException, ServletException {

        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        String loginPath = request.getRequestURI(); // Xác định trang login nào
        String redirectUrl = "/"; // mặc định nếu không có role cụ thể

        for (GrantedAuthority authority : authorities) {
            String role = authority.getAuthority();

            // Nếu là ADMIN
            if (role.equals("ROLE_ADMIN")) {
                // Nếu login từ trang người dùng => không cho phép
                if (loginPath.equals("/login")) {
                    response.sendRedirect("/login?error=admin_only");
                    return;
                }
                redirectUrl = "/admin/dashboard";
                break;
            }

            // Nếu là USER
            else if (role.equals("ROLE_USER")) {
                // Nếu login từ trang admin => không cho phép
                if (loginPath.equals("/admin/login")) {
                    response.sendRedirect("/admin/login?error=user_only");
                    return;
                }
                redirectUrl = "/index";
                break;
            }
        }
        response.sendRedirect(redirectUrl);
    }
}