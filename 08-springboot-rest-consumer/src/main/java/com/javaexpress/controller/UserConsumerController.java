package com.javaexpress.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.javaexpress.dto.UserDto;
import com.javaexpress.service.UserServiceClient;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/consumer/users")
@Slf4j
public class UserConsumerController {

	@Autowired
	private UserServiceClient userServiceClient;
	
	@PostMapping
	@ResponseStatus(code = HttpStatus.CREATED)
	public UserDto create(@RequestBody UserDto userDto) {
		log.info("UserConsumerController {} for create",userDto.getEmailAddress());
		return userServiceClient.createUser(userDto);
	}
	
	@GetMapping(value = "/{userId}")
	public UserDto get(@PathVariable Integer userId) {
		log.info("UserConsumerController {} for create", userId);
		return userServiceClient.getUser(userId);
	}
	
	@PutMapping(value = "/{userId}")
	@ResponseStatus(code = HttpStatus.CREATED)
	public UserDto update(@PathVariable Integer userId, @RequestBody UserDto userDto) {
		log.info("UserConsumerController {} {} for create", userId, userDto.getEmailAddress());
		return userServiceClient.updateUser(userId, userDto);
	}
	
	@DeleteMapping("/{userId}")
	@ResponseStatus(code = HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Integer userId) {
		log.info("UserConsumerController {} for delete",userId);
		userServiceClient.deleteUser(userId);
	}
}
