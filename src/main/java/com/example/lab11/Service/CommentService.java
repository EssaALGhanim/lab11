package com.example.lab11.Service;

import com.example.lab11.Api.ApiException;
import com.example.lab11.Model.Comment;
import com.example.lab11.Model.Post;
import com.example.lab11.Model.User;
import com.example.lab11.Repository.CommentRepository;
import com.example.lab11.Repository.PostRepository;
import com.example.lab11.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public List<Comment> getAllComments(){
        return commentRepository.findAll();
    }

    public void addComment(Comment comment, String username, String password){
        User user = userRepository.findUserByUsernameAndPassword(username, password);
        if (user == null){
            throw new ApiException("Username or Password is incorrect");
        }
        Post post = postRepository.findPostById(comment.getPostId());
        if (post == null){
            throw new ApiException("No post with that Id was found");
        }
        comment.setUserId(user.getId());
        comment.setComment_date(LocalDateTime.now());
        commentRepository.save(comment);
    }
    public void deleteComment(Integer id){
        Comment comment = commentRepository.getCommentById(id);
        if (comment == null){
            throw new ApiException("Comment not found");
        }
        commentRepository.delete(comment);
    }

    public void editComment(Integer id, Comment comment, String username, String password){
        User user = userRepository.findUserByUsernameAndPassword(username, password);
        if (user == null){
            throw new ApiException("Username or Password is incorrect");
        }
        Comment oldComment = commentRepository.getCommentById(id);
        if (oldComment == null || !oldComment.getUserId().equals(user.getId())){
            throw new ApiException("Comment not found");
        }
        oldComment.setContent(comment.getContent());
        commentRepository.save(oldComment);
    }

    public List<Comment> getCommentsByPostId(Integer post_id){
        Post post = postRepository.findPostById(post_id);
        if (post == null){
            throw new ApiException("No post with that Id was found");
        }
        List<Comment> comments = commentRepository.findCommentsByPostId(post_id);
        if (comments == null){
            throw new ApiException("no comments found for posts were found under this post id");
        }
        return comments;
    }

    public void deleteAllPostComments(Integer post_id, String username, String password){
        User user = userRepository.findUserByUsernameAndPassword(username, password);
        if (user == null){
            throw new ApiException("Username or Password is incorrect");
        }
        Post post = postRepository.findPostById(post_id);
        if (post == null || !post.getUserId().equals(user.getId())){
            throw new ApiException("No post with that Id was found under this user's account");
        }
        List<Comment> comments = commentRepository.findCommentsByPostId(post_id);
        if (comments == null){
            throw new ApiException("no comments found for posts were found under this post id");
        }
        commentRepository.deleteAll(comments);
    }

    public List<Comment> getCommentsByUsername(String username){
        User user = userRepository.findUserByUsername(username);
        if (user == null){
            throw new ApiException("User not found");
        }
        List<Comment> comments = commentRepository.findCommentsByUserId(user.getId());
        if (comments == null){
            throw new ApiException("no comments found for posts were found under this user's account");
        }
        return comments;

    }
}
