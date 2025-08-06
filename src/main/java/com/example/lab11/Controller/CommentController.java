package com.example.lab11.Controller;

import com.example.lab11.Api.ApiResponse;
import com.example.lab11.Model.Comment;
import com.example.lab11.Service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/comment")
public class CommentController {

    private final CommentService commentService;

    @GetMapping("/get/all")
    public ResponseEntity<?> getAllComments(){
        return ResponseEntity.status(HttpStatus.OK.value()).body(commentService.getAllComments());
    }
    @PostMapping("/add/{username}/{password}")
    public ResponseEntity<?> addComment(@RequestBody @Valid Comment comment, Errors errors, @PathVariable String username, @PathVariable String password){
        if (errors.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST.value()).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        commentService.addComment(comment, username, password);
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(new ApiResponse("Comment created successfully"));
    }

    @PutMapping("/update/{id}/{username}/{password}")
    public ResponseEntity<?> editComment(@RequestBody @Valid Comment comment, Errors errors, @PathVariable Integer id, @PathVariable String username,@PathVariable String password){
        if (errors.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST.value()).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        commentService.editComment(id, comment, username, password);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Comment edited successfully"));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteComment(@PathVariable Integer id, @PathVariable String username,@PathVariable String password){
        commentService.deleteComment(id);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Comment deleted successfully"));
    }
    @DeleteMapping("/delete/all-user-comments/{username}/{password}")
    public ResponseEntity<?> deleteAllUserComments(@PathVariable String username,@PathVariable String password,@PathVariable Integer post_id){
        commentService.deleteAllPostComments(post_id, username, password);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("All comments deleted successfully"));
    }
    @GetMapping("/get/by-post/{post_id}")
    public ResponseEntity<?> getCommentsByPostId(@PathVariable Integer post_id){
        return ResponseEntity.status(HttpStatus.OK.value()).body(commentService.getCommentsByPostId(post_id));
    }

    @GetMapping("/get/by-user/{username}")
    public ResponseEntity<?> getCommentsByUsername(@PathVariable String username){
        return ResponseEntity.status(HttpStatus.OK.value()).body(commentService.getCommentsByUsername(username));
    }


}
