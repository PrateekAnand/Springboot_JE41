package com.javaexpress.dto;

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
	private String fname;
	private String lname;
	private String emailAddress;
	
	private String phone;
	
	
	
	
}
