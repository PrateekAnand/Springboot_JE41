package com.javaexpress.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import com.javaexpress.dtos.ProductDto;
import com.javaexpress.models.Product;



@Mapper(componentModel = "spring")
public interface IProductMapper {
	
	
	@Mappings({
		@Mapping(source = "name", target = "pname"),
		@Mapping(source = "description", target = "pdescription"),
		@Mapping(source = "createDateTime", target = "pcreateDateTime"),
		@Mapping(source = "price", target = "productPrice"),
		@Mapping(source = "stock", target = "pstock")})		
	ProductDto toDto(Product product);
		
	
	@Mappings({@Mapping(target = "name", source = "pname"),
		@Mapping(target = "description", source = "pdescription"),
		@Mapping(target = "createDateTime", source = "pcreateDateTime"),
		@Mapping(target = "price", source = "productPrice"),
		@Mapping(target = "stock", source = "pstock")})
	Product toEntity(ProductDto productDto);
}
