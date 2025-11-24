package qlda.webdulich.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import qlda.webdulich.models.User;
import qlda.webdulich.repositories.UserRepository;
import qlda.webdulich.services.UserService;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public User findByUsername(String username) {return userRepository.findByUsername(username)
            .orElse(null);
    }

    @Override
    public User findByEmail(String email) {return userRepository.findByEmail(email)
            .orElse(null);}
    @Override
    public User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || auth.getPrincipal().equals("anonymousUser")) {
            return null;
        }

        String email = auth.getName(); // Spring Security dùng email để login
        return userRepository.findByEmail(email).orElse(null);
    }
}
