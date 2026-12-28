package com.shopcart.service;

import com.shopcart.entity.User;
import java.util.List;

public interface UserService {
	User register(User user);

	String verifySecurityQuestion(String username, String question, String answer);

	boolean resetPassword(String username, String newPassword);

	List<User> getAllUsers();

	void blockUser(Integer userId);

	void unblockUser(Integer userId);

	User findByUsername(String username);

	Integer findUserIdByUsername(String username);
}