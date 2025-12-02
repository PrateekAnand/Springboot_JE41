package com.javaexpress.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.javaexpress.dto.UserDto;
import com.javaexpress.models.User;
import com.javaexpress.service.IUserService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {
	
	Logger logger=LoggerFactory.getLogger(UserController.class);
	
	@Autowired
	private IUserService userService;
	
	@PostMapping
	//@ResponseBody
	@ResponseStatus(code = HttpStatus.CREATED)
	@Operation(description = "Create a new user in database",summary = "Create a new user in database")
	public UserDto createUser(@Valid @RequestBody UserDto userDto) {
		logger.info("UserController :: createUser for {}", userDto.getEmailAddress());
		return userService.save(userDto);
	}
	
	@GetMapping("/{userId}")
	@Operation(description = "Fetch User information from Database")
	public UserDto fetchUser(@PathVariable Integer userId) {
		logger.info("UserController :: fetchUser for {}", userId);
		return userService.findById(userId);
	}
	
	@PutMapping("/{userId}")
	@ResponseStatus(code = HttpStatus.CREATED)
	@Operation(description = "Update User information in Database for existing User")
	public UserDto updateUser(@Valid @PathVariable Integer userId, @RequestBody UserDto inputUserDto){
		logger.info("UserController :: updateUser for {} {}", userId, inputUserDto.getEmailAddress());
		return userService.update(userId, inputUserDto);
	}
	
	@DeleteMapping("/{userId}")
	@ResponseStatus(code = HttpStatus.NO_CONTENT)
	@Operation(description = "Delete User from database (Dangerous Operation) - Dont perform")
	public void deleteUser(@PathVariable Integer userId) {
		logger.info("UserController :: deleteUser for {}", userId);
		userService.deletedBy(userId);
	}
}
