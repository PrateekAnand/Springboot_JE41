package com.javaexpress.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.javaexpress.models.Product;
import com.javaexpress.dtos.ProductDto;
import com.javaexpress.mapper.IProductMapper;
import com.javaexpress.repository.IProductRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ProductServiceImpl implements IProductService {
	
	@Autowired
	private IProductMapper productMapper;

	@Autowired
	private IProductRepository productRepository;
	
	@Override
	public ProductDto save(ProductDto productDto) {
		log.info("ProductServiceImpl :: save started for {}", productDto.getPname());
		Product product=productMapper.toEntity(productDto);
		Product dbProduct= productRepository.save(product);
		
		ProductDto result=productMapper.toDto(dbProduct);
		return result;
	}

	@Override
	public ProductDto findById(Integer productId) {
		log.info("ProductServiceImpl :: findById started for {}", productId);
		Optional<Product> optional=productRepository.findById(productId);
		if(optional.isPresent()) {
			Product dbProduct=optional.get();
			ProductDto result=productMapper.toDto(dbProduct);
			return result;
		}else {
			throw new RuntimeException("Product Not Found in DB");
		}
	}

	@Override
	public ProductDto update(Integer productId, ProductDto productDto) {
		log.info("ProductServiceImpl :: update started for {} {}", productId, productDto.getPname());
		ProductDto dbProductDto = findById(productId);
		
		Product product=productMapper.toEntity(productDto);
		product.setId(dbProductDto.getId());
		
		Product dbProduct=productRepository.save(product); // updating the record in db
		ProductDto result = productMapper.toDto(dbProduct);
		return result;
	}

	@Override
	public void deletedById(Integer productId) {
		log.info("ProductServiceImpl :: deleteById started for {}", productId);
		ProductDto dbProductDto = findById(productId);
		
		productRepository.deleteById(productId);
		
	}

}
