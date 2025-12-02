package com.javaexpress.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {

	private Integer userId;
	
	@Size(min = 3,max = 20, message = "Name must be between 3 to 20 characters")
	private String fname;
	
	@NotNull
	//@JsonIgnore
	private String lname;
	
	@Email
	private String emailAddress;
	
	@Size(min = 10, max = 10, message = "Phone no. must be 10 characters")
	private String phone;
	
	
	
	
}
