package com.javaexpress.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDto {
	
	private Long id;
	private String pname;
	private String pdescription;
	private BigDecimal productPrice;
	private Integer pstock;
	
	@JsonIgnore
	private LocalDateTime pcreateDateTime= LocalDateTime.now();
}
