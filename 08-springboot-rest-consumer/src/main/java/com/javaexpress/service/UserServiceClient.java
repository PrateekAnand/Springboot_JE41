package com.javaexpress.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import com.javaexpress.dto.UserDto;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class UserServiceClient {

	@Autowired
	private RestTemplate restTemplate;
	
	@Value("${user.endpoint}")
	private String url;
	
	@Value("${user.get_del.endpoint}")
	private String get_del_Url;
	
	public UserDto createUser(UserDto userDto) {
		log.info("UserServiceClient {} for createUser",userDto.getEmailAddress());
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setAccept(List.of(MediaType.APPLICATION_JSON));
		
		HttpEntity<UserDto> entity = new HttpEntity<>(userDto,headers);
		try {
			
			ResponseEntity<UserDto> responseEntity = restTemplate.exchange(url, HttpMethod.POST,entity,UserDto.class);
			return responseEntity.getBody();
			
		}catch(ResourceAccessException ex) {
			log.info("Network error {} ",ex.getMessage());
			throw new ResourceAccessException("Something went wrong Please after sometime");
		}
		catch(HttpClientErrorException | HttpServerErrorException ex) {
			log.info("Http error while creating user object ",ex.getStatusCode());
			throw new RuntimeException("");
		}catch(Exception ex) {
			log.info("Unexpected error {}",ex.getMessage());
			throw new RuntimeException();
		}
		
	}
	
	public UserDto getUser(Integer userId) {
		//System.out.println("UserServiceClient.getUser()");
		log.info("UserServiceClient {} for getUser",userId);

		HttpHeaders headers = new HttpHeaders();
		//headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setAccept(List.of(MediaType.APPLICATION_JSON));
		Map<String, Object> uriVariables = new HashMap<>();
		uriVariables.put("userId", userId);
		HttpEntity<UserDto> entity = new HttpEntity<>(headers);
		try {
			
			ResponseEntity<UserDto> responseEntity = restTemplate.exchange(get_del_Url, HttpMethod.GET,entity,UserDto.class, uriVariables);
			return responseEntity.getBody();
			
		}catch(ResourceAccessException ex) {
			log.info("Network error {} ",ex.getMessage());
			throw new ResourceAccessException("Something went wrong Please after sometime");
		}
		catch(HttpClientErrorException | HttpServerErrorException ex) {
			log.info("Http error while getting user object ",ex.getStatusCode());
			throw new RuntimeException("");
		}catch(Exception ex) {
			log.info("Unexpected error {}",ex.getMessage());
			throw new RuntimeException();
		}
		
	}
	
	public UserDto updateUser(Integer userId, UserDto userDto) {
		log.info("UserServiceClient {} {} for updateUser",userId, userDto.getEmailAddress());
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setAccept(List.of(MediaType.APPLICATION_JSON));
		Map<String, Object> uriVariables = new HashMap<>();
		uriVariables.put("userId", userId);
		HttpEntity<UserDto> entity = new HttpEntity<>(userDto,headers);
		try {
			
			ResponseEntity<UserDto> responseEntity = restTemplate.exchange(get_del_Url, HttpMethod.PUT,entity,UserDto.class, userId);
			return responseEntity.getBody();
			
		}catch(ResourceAccessException ex) {
			log.info("Network error {} ",ex.getMessage());
			throw new ResourceAccessException("Something went wrong Please after sometime");
		}
		catch(HttpClientErrorException | HttpServerErrorException ex) {
			log.info("Http error while updating user object ",ex.getStatusCode());
			throw new RuntimeException("");
		}catch(Exception ex) {
			log.info("Unexpected error {}",ex.getMessage());
			throw new RuntimeException();
		}
		
	}
	
	public void deleteUser(Integer userId) {
		log.info("UserServiceClient {} for deleteUser",userId);
		HttpHeaders headers = new HttpHeaders();
		//headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setAccept(List.of(MediaType.APPLICATION_JSON));
		
		HttpEntity<UserDto> entity = new HttpEntity<>(headers);
		try {
			
			ResponseEntity<UserDto> responseEntity = restTemplate.exchange(get_del_Url, HttpMethod.DELETE,entity,UserDto.class, userId);
			//return responseEntity.getBody();
			
		}catch(ResourceAccessException ex) {
			log.info("Network error {} ",ex.getMessage());
			throw new ResourceAccessException("Something went wrong Please after sometime");
		}
		catch(HttpClientErrorException | HttpServerErrorException ex) {
			log.info("Http error while deleting user object ",ex.getStatusCode());
			throw new RuntimeException("");
		}catch(Exception ex) {
			log.info("Unexpected error {}",ex.getMessage());
			throw new RuntimeException();
		}
		
	}
}
