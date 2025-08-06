package com.example.lab11.Service;

import com.example.lab11.Api.ApiException;
import com.example.lab11.Model.Category;
import com.example.lab11.Model.Post;
import com.example.lab11.Model.User;
import com.example.lab11.Repository.CategoryRepository;
import com.example.lab11.Repository.PostRepository;
import com.example.lab11.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
@Service
public class PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    public void addPost(Post post, String username, String password) {
        User user = userRepository.findUserByUsernameAndPassword(username, password);
        if (user == null) {
            throw new ApiException("Username or Password is incorrect");
        }
        Category category = categoryRepository.findCategoriesById(post.getCategoryId());
        if (category == null) {
            throw new ApiException("Category not found");
        }
        post.setUserId(user.getId());
        post.setPublish_date(LocalDateTime.now());
        postRepository.save(post);
    }

    public void editPost(Integer id, Post post, String username, String password){
        User user = userRepository.findUserByUsernameAndPassword(username, password);
        if (user == null){
            throw new ApiException("Username or Password is incorrect");
        }
        Post oldPost = postRepository.findPostById(id);
        if (oldPost == null || !Objects.equals(oldPost.getUserId(), user.getId())) {
            throw new ApiException("Post not found");
        }
        oldPost.setTitle(post.getTitle());
        oldPost.setContent(post.getContent());
        oldPost.setCategoryId(post.getCategoryId());
        postRepository.save(oldPost);
    }

    public void deletePost(Integer id) {
        Post oldPost = postRepository.findPostById(id);
        if (oldPost == null) {
            throw new ApiException("Post not found");
        }
        postRepository.delete(oldPost);
    }

    public List<Post> getPostsByUsername(String username){
        User user = userRepository.findUserByUsername(username);
        if (user == null){
            throw new ApiException("User not found");
        }
        List<Post> posts = postRepository.findPostsByUserId((user.getId()));
        if (posts == null){
            throw new ApiException("Posts not found");
        }
        return posts;
    }

    public List<Post> getPostsAfter(LocalDate date){
        LocalDateTime dateTime = date.atStartOfDay();
        List<Post> posts = postRepository.getPostsAfter(dateTime);
        if (posts == null){
            throw new ApiException("Post not found");
        }
        return posts;
    }

    public List<Post> getPostsByCategoryName(String categoryName){
        Category category = categoryRepository.findCategoryByName(categoryName);
        if (category == null){
            throw new ApiException("Category not found");
        }
        List<Post> posts = postRepository.findPostsByCategoryId(category.getId());
        if (posts == null){
            throw new ApiException("Post not found");
        }
        return posts;
    }

    public void deleteAllUserPosts(String username, String password){
        User user = userRepository.findUserByUsernameAndPassword(username, password);
        if (user == null){
            throw new ApiException("Username or Password is incorrect");
        }

        List<Post> posts = postRepository.findPostsByUserId(user.getId());
        if (posts == null){
            throw new ApiException("Post not found");
        }
        postRepository.deleteAll(posts);
    }

}
