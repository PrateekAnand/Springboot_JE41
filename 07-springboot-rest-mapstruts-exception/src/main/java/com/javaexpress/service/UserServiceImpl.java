package com.javaexpress.service;

import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.javaexpress.dto.UserDto;
import com.javaexpress.exception.RecordAlreadyExistsException;
import com.javaexpress.exception.UserNotFoundException;
import com.javaexpress.mapper.UserMapper;
import com.javaexpress.models.User;
import com.javaexpress.repository.UserRepository;

@Service 
public class UserServiceImpl implements IUserService{
	
	@Autowired
	private UserMapper userMapper;
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public UserDto save(UserDto userDto) {
		/*
		UserDto dbUserDto = findByEmail(userDto.getEmailAddress());
		if(dbUserDto!=null)
			throw new RecordAlreadyExistsException("Another user already exists in DB with the same email address");
		*/
		// input data to entity
		User user = userMapper.toEntity(userDto);
		user.setUserId(null);
		User dbUser = userRepository.save(user);
		
		// entity to userdto
		UserDto result = userMapper.toDto(dbUser);
		
		return result; // creating
	}
	/*
	public UserDto findByEmail(String email) {
		Optional<User> optional = userRepository.findByEma
	}
	*/
	@Override
	public UserDto findById(Integer userId) {
		Optional<User> optional = userRepository.findById(userId);
		if(optional.isPresent()) {
			User dbUser=optional.get();
			UserDto result = userMapper.toDto(dbUser);
			return result;
		}else {
			throw new UserNotFoundException("User Not Found in DB");
		}
	}
	
	public User findByIdUsingJava8(Integer userId) {
		return userRepository.findById(userId)
				.orElseThrow(() -> new UserNotFoundException("User Not Found in DB"));
	}

	@Override
	public UserDto update(Integer userId, UserDto userDto) {
		UserDto dbUserDto = findById(userId);
		
		User user=userMapper.toEntity(userDto);
		user.setUserId(dbUserDto.getUserId());
		User dbUser= userRepository.save(user); // updating the record in db
		
		// entity to userdto
		UserDto result = userMapper.toDto(dbUser);

		return result; // creating
	}

	@Override
	public void deletedBy(Integer userId) {
		UserDto dbUserDto = findById(userId);
		
		userRepository.deleteById(userId);
	}

	
	
	
}
