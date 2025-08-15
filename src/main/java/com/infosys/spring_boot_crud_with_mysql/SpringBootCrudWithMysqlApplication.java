package com.infosys.spring_boot_crud_with_mysql;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;

@SpringBootApplication
@OpenAPIDefinition(
	  info = @Info(
			  	title = "E-COMMERCE-WEB-APP",
			  	version = "2.0",
			  	contact = @Contact(
			  				name = "JSPIDER",
			  				email = "jspider@noida.com",
			  				url = "www.qspider.com"
			  			
			  			)
			  
			  )
)
public class SpringBootCrudWithMysqlApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootCrudWithMysqlApplication.class, args);
	}

}
