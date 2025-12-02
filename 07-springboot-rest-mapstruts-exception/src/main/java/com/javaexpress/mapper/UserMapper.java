package com.javaexpress.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.javaexpress.dto.UserDto;
import com.javaexpress.models.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
	
	@Mapping(source = "firstName", target = "fname")
	@Mapping(source = "lastName", target = "lname")
	@Mapping(source = "email", target = "emailAddress")
	UserDto toDto(User user);
	
	@Mapping(source = "fname", target = "firstName")
	@Mapping(source = "lname", target = "lastName")
	@Mapping(source = "emailAddress", target = "email")
	User toEntity(UserDto userDto);
}
