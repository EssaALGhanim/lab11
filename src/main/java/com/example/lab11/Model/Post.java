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
public class Post {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "category id is required")
    @Column(columnDefinition = "int not null")
    private Integer categoryId;

    //@NotNull(message = "user id is required") will be checked in the add
    @Column(columnDefinition = "int not null")
    private Integer userId;

    @NotEmpty(message = "title is required")
    @Column(columnDefinition = "varchar(30) not null")
    private String title;

    @NotEmpty(message = "content is required")
    @Size(max = 300, message = "Content must be 300 characters at most")
    @Column(columnDefinition = "varchar(300) not null")
    private String content;

    @NotNull(message = "publish date is required")
    @Column(columnDefinition = "datetime not null")
    private LocalDateTime publish_date = LocalDateTime.now();


}
