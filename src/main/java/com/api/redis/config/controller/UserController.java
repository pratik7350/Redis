package com.api.redis.config.controller;

import java.util.Map;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.api.redis.config.dao.UserDao;
import com.api.redis.config.model.User;


@RestController
@RequestMapping("api/users")
public class UserController {
	@Autowired
	private UserDao dao;

	@PostMapping
	public User createUser(@RequestBody User user) {
	  	user.setUserId(UUID.randomUUID().toString());
		return dao.save(user);
	}

	@GetMapping("{userId}")
	public User getUser(@PathVariable String userId) {
		User user = dao.get(userId);
		return user;
	}

	@GetMapping
	public Map<Object, Object> getAll() {
		Map<Object, Object> all = dao.findAll();
		return all;
	}

	@DeleteMapping("{userId}")
	public String deleteUser(@PathVariable String userId) {
	   	dao.delete(userId);
		return "User is deleted with userId :: " + userId;
	}

}
