package com.userservice.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.userservice.model.User;
import com.userservice.repository.UserServiceRepository;
import com.userservice.service.UserService;

@Service
public class UserServiceImpl implements UserService {
	@Autowired
	private UserServiceRepository userServiceRepository;

	@Override
	public User saveUser(User user) {
		// TODO Auto-generated method stub
		return userServiceRepository.save(user);
	}

	@Override
	public List<User> getUser() {
		// TODO Auto-generated method stub
		return userServiceRepository.findAll();
	}

	@Override
	public Optional<User> updateUser(String userId, User user) {
		return userServiceRepository.findById(userId).map(existing -> {
			existing.setEmail(user.getEmail());
			existing.setName(user.getName());
			existing.setPassword(user.getPassword());
			existing.setRole(user.getRole());
			return userServiceRepository.save(existing);
		});
	}

	@Override
	public Optional<User> getUserById(String userId) {
		// TODO Auto-generated method stub
		return userServiceRepository.findByUserId(userId);
	}

	@Override
	public String deleteUserById(String userId) {
		Optional<User> user = userServiceRepository.findByUserId(userId);
		if (user.isPresent()) {
			userServiceRepository.deleteById(userId);
			return "User deleted suceessfully";
		} else {
			return ("User not Found with Id" + userId);
		}

	}

}
