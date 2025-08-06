package com.example.lab11.Controller;

import com.example.lab11.Api.ApiResponse;
import com.example.lab11.Model.Post;
import com.example.lab11.Service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/post")
public class PostController {

    private final PostService postService;

    @GetMapping("/get/all")
    public ResponseEntity<?> getAllPosts(){
        return ResponseEntity.status(HttpStatus.OK.value()).body(postService.getAllPosts());
    }

    @PostMapping("/add/{username}/{password}")
    public ResponseEntity<?> addPost(@RequestBody @Valid Post post, @PathVariable String username,@PathVariable String password, Errors errors){
        if (errors.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST.value()).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        postService.addPost(post, username, password);
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(new ApiResponse("Post created successfully"));
    }

    @PutMapping("/update/{id}/{username}/{password}")
    public ResponseEntity<?> editPost(@PathVariable Integer id, @RequestBody @Valid Post post, @PathVariable String username,@PathVariable String password, Errors errors){
        if (errors.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST.value()).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        postService.editPost(id, post, username, password);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Post edited successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePost(@PathVariable Integer id){
        postService.deletePost(id);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Post deleted successfully"));
    }

    @DeleteMapping("/delete/all-user-posts/{username}/{password}")
    public ResponseEntity<?> deleteAllUserPosts(@PathVariable String username,@PathVariable String password){
        postService.deleteAllUserPosts(username, password);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("All posts deleted successfully"));
    }

    @GetMapping("/get/by-user/{username}")
    public ResponseEntity<?> getPostsByUsername(@PathVariable String username){
        return ResponseEntity.status(HttpStatus.OK.value()).body(postService.getPostsByUsername(username));
    }

    @GetMapping("/get/by-category/{categoryName}")
    public ResponseEntity<?> getPostsByCategoryName(@PathVariable String categoryName){
        return ResponseEntity.status(HttpStatus.OK.value()).body(postService.getPostsByCategoryName(categoryName));
    }

    @GetMapping("/get/by-date/{date}")
    public ResponseEntity<?> getPostsAfterDate(@PathVariable LocalDate date){
        return ResponseEntity.status(HttpStatus.OK.value()).body(postService.getPostsAfter(date));
    }





}
