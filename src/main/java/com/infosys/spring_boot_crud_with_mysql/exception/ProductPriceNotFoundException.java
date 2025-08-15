package com.infosys.spring_boot_crud_with_mysql.exception;

public class ProductPriceNotFoundException extends RuntimeException {


	public ProductPriceNotFoundException(String msg){
		
		super(msg);
	}
	
}
