package com.javaexpress.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.javaexpress.dtos.ProductDto;
import com.javaexpress.service.IProductService;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/products")
@Slf4j
public class ProductController {
	
	@Autowired
	private IProductService productService;
	
	@PostMapping
	//@ResponseBody
	@ResponseStatus(code = HttpStatus.CREATED)
	public ProductDto createProduct(@Valid @RequestBody ProductDto inputProductDto) {
		log.info("ProductController :: createProduct started for {}", inputProductDto.getPname());
		return productService.save(inputProductDto);
	}
	
	@GetMapping("/{productId}")
	public ProductDto fetchProduct(@PathVariable Integer productId) {
		log.info("ProductController :: fetchProduct started for {}", productId);
		return productService.findById(productId);
	}
	
	@PutMapping("/{productId}")
	@ResponseStatus(code = HttpStatus.CREATED)
	public ProductDto updateProduct(@PathVariable Integer productId, @Valid @RequestBody ProductDto inputProductDto){
		log.info("ProductController :: updateProduct started for {} {}", productId, inputProductDto.getPname());
		return productService.update(productId, inputProductDto);
	}
	
	@DeleteMapping("/{productId}")
	@ResponseStatus(code = HttpStatus.NO_CONTENT)
	public void deleteProduct(@PathVariable Integer productId) {
		log.info("ProductController :: deleteProduct started for {}", productId);
		productService.deletedById(productId);
	}
}
