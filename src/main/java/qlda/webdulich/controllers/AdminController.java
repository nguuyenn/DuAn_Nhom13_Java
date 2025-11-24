package qlda.webdulich.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import qlda.webdulich.models.User;
import qlda.webdulich.models.Place;
import qlda.webdulich.models.Post;
import qlda.webdulich.repositories.UserRepository;
import qlda.webdulich.repositories.PlaceRepository;
import qlda.webdulich.repositories.PostRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PlaceRepository placeRepository;

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    // ------------------- ADMIN LOGIN -------------------
    @GetMapping("/login")
    @PreAuthorize("permitAll()") // Cho phép tất cả truy cập trang login
    public String adminLogin(@RequestParam(value = "error", required = false) String error,
                             @RequestParam(value = "logout", required = false) String logout,
                             Model model) {
        if(error != null){
            model.addAttribute("errorMessage", "Sai tên đăng nhập hoặc mật khẩu!");
        }
        if(logout != null){
            model.addAttribute("logoutMessage", "Bạn đã đăng xuất thành công!");
        }
        model.addAttribute("pageTitle", "Đăng nhập Quản trị");
        return "admin/login";
    }

    // Dashboard
    @GetMapping("/dashboard")
    public String dashboard(Model model){
        model.addAttribute("pageTitle", "Bảng điều khiển Admin");
        return "admin/dashboard";
    }

    // ------------------- USERS -------------------
    @GetMapping("/users")
    public String listUsers(Model model){
        List<User> users = userRepository.findAll();
        model.addAttribute("users", users);
        return "admin/users";
    }

    // Form thêm mới User
    @GetMapping("/users/new")
    public String newUserForm(Model model){
        model.addAttribute("user", new User());
        model.addAttribute("formTitle", "➕ Thêm Người dùng");
        model.addAttribute("actionUrl", "/admin/users/new");
        return "admin/user_form";
    }

    // Xử lý thêm mới User
    @PostMapping("/users/new")
    public String createUser(@ModelAttribute User user, Model model){
        // Kiểm tra email/username tồn tại
        if(userRepository.existsByEmail(user.getEmail())){
            model.addAttribute("error", "Email đã tồn tại!");
            model.addAttribute("formTitle", "➕ Thêm Người dùng");
            model.addAttribute("actionUrl", "/admin/users/new");
            return "admin/user_form";
        }
        if(userRepository.existsByUsername(user.getUsername())){
            model.addAttribute("error", "Tên người dùng đã tồn tại!");
            model.addAttribute("formTitle", "➕ Thêm Người dùng");
            model.addAttribute("actionUrl", "/admin/users/new");
            return "admin/user_form";
        }

        // Encode password trước khi lưu
        if(user.getPasswordHash() != null && !user.getPasswordHash().isEmpty()){
            user.setPasswordHash(passwordEncoder.encode(user.getPasswordHash()));
        } else {
            model.addAttribute("error", "Mật khẩu không được để trống!");
            model.addAttribute("formTitle", "➕ Thêm Người dùng");
            model.addAttribute("actionUrl", "/admin/users/new");
            return "admin/user_form";
        }

        userRepository.save(user);
        return "redirect:/admin/users";
    }

    // Form sửa User
    @GetMapping("/users/edit/{id}")
    public String editUserForm(@PathVariable("id") Long id, Model model){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        model.addAttribute("user", user);
        model.addAttribute("formTitle", "✏️ Sửa Người dùng");
        model.addAttribute("actionUrl", "/admin/users/edit/" + id);
        return "admin/user_form";
    }

    // Xử lý sửa User
    @PostMapping("/users/edit/{id}")
    public String updateUser(@PathVariable("id") Long id, @ModelAttribute User user){
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        existingUser.setUsername(user.getUsername());
        existingUser.setEmail(user.getEmail());
        existingUser.setRole(user.getRole());
        existingUser.setStatus(user.isStatus());

        // Nếu password được nhập mới → encode và cập nhật
        if(user.getPasswordHash() != null && !user.getPasswordHash().isEmpty()){
            existingUser.setPasswordHash(passwordEncoder.encode(user.getPasswordHash()));
        }

        userRepository.save(existingUser);
        return "redirect:/admin/users";
    }

    // Xóa User
    @PostMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable("id") Long id){
        userRepository.deleteById(id);
        return "redirect:/admin/users";
    }

    // ------------------- PLACES -------------------
    @GetMapping("/places")
    public String listPlaces(Model model){
        List<Place> places = placeRepository.findAll();
        model.addAttribute("places", places);
        return "admin/places";
    }

    @GetMapping("/places/new")
    public String newPlaceForm(Model model){
        model.addAttribute("place", new Place());
        return "admin/place_form";
    }

    @PostMapping("/places/new")
    public String createPlace(@ModelAttribute Place place){
        placeRepository.save(place);
        return "redirect:/admin/places";
    }

    @GetMapping("/places/edit/{id}")
    public String editPlaceForm(@PathVariable("id") Long id, Model model){
        Place place = placeRepository.findById(id).orElseThrow(() -> new RuntimeException("Place not found"));
        model.addAttribute("place", place);
        return "admin/place_form";
    }

    @PostMapping("/places/edit/{id}")
    public String updatePlace(@PathVariable("id") Long id, @ModelAttribute Place place){
        place.setPlaceId(id);
        placeRepository.save(place);
        return "redirect:/admin/places";
    }

    @PostMapping("/places/delete/{id}")
    public String deletePlace(@PathVariable("id") Long id){
        placeRepository.deleteById(id);
        return "redirect:/admin/places";
    }

    // ------------------- POSTS -------------------
    @GetMapping("/news")
    public String listPosts(Model model){
        List<Post> posts = postRepository.findAll();
        model.addAttribute("posts", posts);
        return "admin/news";
    }

    @GetMapping("/news/new")
    public String newPostForm(Model model){
        model.addAttribute("post", new Post());
        return "admin/post_form";
    }

    @PostMapping("/news/new")
    public String createPost(@ModelAttribute Post post){
        postRepository.save(post);
        return "redirect:/admin/news";
    }

    @GetMapping("/news/edit/{id}")
    public String editPostForm(@PathVariable("id") Long id, Model model){
        Post post = postRepository.findById(id).orElseThrow(() -> new RuntimeException("Post not found"));
        model.addAttribute("post", post);
        return "admin/post_form";
    }

    @PostMapping("/news/edit/{id}")
    public String updatePost(@PathVariable("id") Long id, @ModelAttribute Post post){
        post.setPostId(id);
        postRepository.save(post);
        return "redirect:/admin/news";
    }

    @PostMapping("/news/delete/{id}")
    public String deletePost(@PathVariable("id") Long id){
        postRepository.deleteById(id);
        return "redirect:/admin/news";
    }
}
