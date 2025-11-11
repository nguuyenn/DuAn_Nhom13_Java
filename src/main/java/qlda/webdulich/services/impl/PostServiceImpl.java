package qlda.webdulich.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import qlda.webdulich.models.Post;
import qlda.webdulich.repositories.PostRepository;
import qlda.webdulich.services.PostService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;

    @Override
    public List<Post> getAllPublishedPosts() {
        return postRepository.findByIsPublishedTrueOrderByCreatedAtDesc();
    }

    @Override
    public List<Post> searchPosts(String keyword) {
        return postRepository.findByTitleContainingIgnoreCaseAndIsPublishedTrue(keyword);
    }

    @Override
    public Post getPostById(Long id) {
        return postRepository.findById(id).orElse(null);
    }
}
