package com.javaexpress.service;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.javaexpress.dto.UserDto;
import com.javaexpress.models.User;
import com.javaexpress.repository.UserRepository;

@Service 
public class UserServiceImpl implements IUserService{
	
	Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

	@Autowired
	private UserRepository userRepository;

	@Override
	public UserDto save(UserDto userDto) {
		

		// input data to entity
		User user = new User();
		user.setFirstName(userDto.getFname());
		user.setLastName(userDto.getLname());
		user.setEmail(userDto.getEmailAddress());
		user.setPhone(userDto.getPhone());
		
		User dbUser = userRepository.save(user);
		
		// entity to userdto
		UserDto result = new UserDto();
		result.setEmailAddress(dbUser.getEmail());
		result.setFname(dbUser.getFirstName());
		result.setLname(dbUser.getLastName());
		result.setPhone(dbUser.getPhone());
		result.setUserId(dbUser.getUserId());
		
		return result; // creating
	}

	@Override
	public UserDto findById(Integer userId) {
		Optional<User> optional = userRepository.findById(userId);
		if(optional.isPresent()) {
			User dbUser=optional.get();
			UserDto result = new UserDto();
			result.setEmailAddress(dbUser.getEmail());
			result.setFname(dbUser.getFirstName());
			result.setLname(dbUser.getLastName());
			result.setPhone(dbUser.getPhone());
			result.setUserId(dbUser.getUserId());
			return result;
		}else {
			throw new RuntimeException("User Not Found in DB");
		}
	}
	
	public User findByIdUsingJava8(Integer userId) {
		return userRepository.findById(userId)
				.orElseThrow(() -> new RuntimeException("User Not Found in DB"));
	}

	@Override
	public UserDto update(Integer userId, UserDto userDto) {
		UserDto userDtoDB = findById(userId);
		
		User user=new User();
		user.setUserId(userDtoDB.getUserId());
		user.setFirstName(userDto.getFname());
		user.setLastName(userDto.getLname());
		user.setEmail(userDto.getEmailAddress());
		user.setPhone(userDto.getPhone());
		User dbUser = userRepository.save(user); // updating the record in db
		
		// entity to userdto
		UserDto result = new UserDto();
		result.setEmailAddress(dbUser.getEmail());
		result.setFname(dbUser.getFirstName());
		result.setLname(dbUser.getLastName());
		result.setPhone(dbUser.getPhone());
		result.setUserId(dbUser.getUserId());

		return result; // creating
	}

	@Override
	public void deletedBy(Integer userId) {
		UserDto userDtoDB = findById(userId);
		
		User userDB=new User();
		userDB.setUserId(userDtoDB.getUserId());
		userDB.setFirstName(userDtoDB.getFname());
		userDB.setLastName(userDtoDB.getLname());
		userDB.setEmail(userDtoDB.getEmailAddress());
		userDB.setPhone(userDtoDB.getPhone());
		userRepository.deleteById(userDB.getUserId());
	}

	
	
	
}
