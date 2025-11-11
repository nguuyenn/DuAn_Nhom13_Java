package qlda.webdulich.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import qlda.webdulich.models.Post;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findByIsPublishedTrueOrderByCreatedAtDesc();
    List<Post> findByTitleContainingIgnoreCaseAndIsPublishedTrue(String keyword);
}
