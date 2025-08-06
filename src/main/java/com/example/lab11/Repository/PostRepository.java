package com.example.lab11.Repository;

import com.example.lab11.Model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Integer> {

    Post findPostById(Integer id);

    List<Post> findPostsByUserId(Integer userId);

    @Query("select p from Post p where p.publish_date >= ?1")
    List<Post> getPostsAfter(LocalDateTime dateTime);

    List<Post> findPostsByCategoryId(Integer categoryId);
}
