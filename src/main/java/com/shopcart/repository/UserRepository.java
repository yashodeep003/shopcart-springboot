package com.shopcart.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.shopcart.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByUsername(String username);
    Optional<User> findByUsernameAndQuestionAndAnswer(String username, String question, String answer);

    @Modifying
    @Query("update User u set u.status = 'blocked' where u.userId = :id")
    int blockUser(@Param("id") Integer id);

    @Modifying
    @Query("update User u set u.status = 'active' where u.userId = :id")
    int unblockUser(@Param("id") Integer id);
}