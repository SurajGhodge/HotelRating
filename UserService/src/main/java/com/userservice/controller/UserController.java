package com.userservice.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.userservice.model.User;
import com.userservice.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
	@Autowired
	private UserService userService;

	@PostMapping
	public User addUser(@RequestBody User user) {
		return userService.saveUser(user);
	}

	@GetMapping
	public List<User> getUser() {
		return userService.getUser();
	}

	@GetMapping("/{userId}")
	public Optional<User> getUserById(@PathVariable String userId) {
		return userService.getUserById(userId);
	}

	@PutMapping("/{userId}")
	public Optional<User> updateUser(@PathVariable String userId, @RequestBody User user) {
		return userService.updateUser(userId, user);
	}

	@DeleteMapping("/{userId}")
	public String deleteUser(@PathVariable String userId) {
		return userService.deleteUserById(userId);
	}

}
