package com.userservice.service;

import java.util.List;
import java.util.Optional;

import com.userservice.model.User;

public interface UserService {
	public User saveUser(User user);

	public List<User> getUser();

	public Optional<User> updateUser(String userid, User user);

	public Optional<User> getUserById(String userId);

	public String deleteUserById(String userId);
}
