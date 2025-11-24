package qlda.webdulich.services;

import qlda.webdulich.models.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    List<User> getAllUsers();
    Optional<User> getUserById(Long id);
    Optional<User> getUserByEmail(String email);
    User saveUser(User user);
    void deleteUser(Long id);
    User findByUsername(String username);
    User findByEmail(String email);
    User getCurrentUser();
}
