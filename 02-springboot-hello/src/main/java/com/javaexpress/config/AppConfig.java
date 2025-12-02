package com.javaexpress.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
//@Component
public class AppConfig {

    @Bean
    RestTemplate geRestTemplate() {
		System.out.println("getRestTemplate");
		return new RestTemplate();
	}
}
