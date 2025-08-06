package com.example.lab11.Repository;

import com.example.lab11.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {


    User findUserById(Integer id);

    User findUserByUsername(String username);

    @Query("select u from User u where u.created_at >= ?1")
    List<User> getUsersAfter(LocalDateTime date);

    User findUserByUsernameAndPassword(String username, String password);
}
