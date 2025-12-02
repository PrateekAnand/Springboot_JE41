package com.javaexpress.exception;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ErrorAPI {
	private String message;
	private String status;
	private String errorString;
	private LocalDateTime localDateTime;
}
