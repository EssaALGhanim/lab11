package com.example.lab11.Repository;

import com.example.lab11.Model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Integer> {
    Comment getCommentById(Integer id);

    List<Comment> findCommentsByPostId(Integer postId);

    List<Comment> findCommentsByUserId(Integer userId);
}
