package com.example.lab11.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Comment {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "post id is required")
    @Column(columnDefinition = "int not null")
    private Integer postId;
    //@NotNull(message = "user id is required") Added at the service
    @Column(columnDefinition = "int not null")
    private Integer userId;

    @NotEmpty(message = "content is required")
    @Size(max = 250, message = "Content must be 250 characters at most")
    @Column(columnDefinition = "varchar(250) not null")
    private String content;

    @NotNull(message = "comment date is required")
    @Column(columnDefinition = "datetime not null")
    private LocalDateTime comment_date = LocalDateTime.now();
}
