package com.shopcart.serviceIMPL;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.shopcart.entity.User;
import com.shopcart.repository.UserRepository;
import com.shopcart.service.UserService;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User register(User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username already exists");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setStatus("active");
        return userRepository.save(user);
    }

    @Override
    public String verifySecurityQuestion(String username, String question, String answer) {
        return userRepository.findByUsernameAndQuestionAndAnswer(username, question, answer)
                .map(u -> "success")
                .orElse("Invalid security question or answer");
    }

    @Override
    public boolean resetPassword(String username, String newPassword) {
        return userRepository.findByUsername(username).map(u -> {
            u.setPassword(passwordEncoder.encode(newPassword));
            userRepository.save(u);
            return true;
        }).orElse(false);
    }

    @Override
    public List<User> getAllUsers() { return userRepository.findAll(); }

    @Override
    public void blockUser(Integer userId) { userRepository.blockUser(userId); }

    @Override
    public void unblockUser(Integer userId) { userRepository.unblockUser(userId); }

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }

    @Override
    public Integer findUserIdByUsername(String username) {
        return userRepository.findByUsername(username).map(User::getUserId).orElse(-1);
    }
}