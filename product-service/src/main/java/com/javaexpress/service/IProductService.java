package com.javaexpress.service;

import com.javaexpress.dtos.ProductDto;

public interface IProductService {
	
	ProductDto save(ProductDto product);
	ProductDto findById(Integer productId);
	ProductDto update(Integer productId,ProductDto product);
	void deletedById(Integer productId);

}
