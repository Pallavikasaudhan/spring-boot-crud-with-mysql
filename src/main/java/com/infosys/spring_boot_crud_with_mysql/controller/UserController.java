package com.infosys.spring_boot_crud_with_mysql.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/user")
public class UserController {

	@GetMapping(value = "/get")
	public String getName() {
		
		return "NDTV-NEWS";
	}
}
