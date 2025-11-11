package qlda.webdulich.services;

import qlda.webdulich.models.Post;

import java.util.List;

public interface PostService {
    List<Post> getAllPublishedPosts();
    List<Post> searchPosts(String keyword);
    Post getPostById(Long id);
}
