package qlda.webdulich.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import qlda.webdulich.models.Post;
import qlda.webdulich.services.PostService;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/news")
public class PostController {

    private final PostService postService;

    @GetMapping
    public String listNews(@RequestParam(required = false) String keyword, Model model) {
        List<Post> posts = (keyword == null || keyword.isEmpty())
                ? postService.getAllPublishedPosts()
                : postService.searchPosts(keyword);

        model.addAttribute("news", posts);
        model.addAttribute("keyword", keyword);
        return "news"; // -> templates/news.html
    }

    @GetMapping("/{id}")
    public String viewPost(@PathVariable Long id, Model model) {
        Post post = postService.getPostById(id);
        if (post == null || !post.isPublished()) {
            return "redirect:/news";
        }
        model.addAttribute("post", post);
        return "post-detail"; // -> templates/post-detail.html
    }
}
