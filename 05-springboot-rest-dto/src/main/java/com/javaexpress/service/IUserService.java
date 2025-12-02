package com.javaexpress.service;

import com.javaexpress.dto.UserDto;
import com.javaexpress.models.User;

public interface IUserService {

	UserDto save(UserDto user);
	UserDto findById(Integer userId);
	UserDto update(Integer userId,UserDto userDto);
	void deletedBy(Integer userId);
}
