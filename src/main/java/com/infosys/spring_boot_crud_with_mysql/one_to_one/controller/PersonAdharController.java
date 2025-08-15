package com.infosys.spring_boot_crud_with_mysql.one_to_one.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.infosys.spring_boot_crud_with_mysql.one_to_one.dao.PersonAdharDao;
import com.infosys.spring_boot_crud_with_mysql.one_to_one.entity.Person;

@RestController
@RequestMapping(value = "personAdhar")
public class PersonAdharController {

	@Autowired
	private PersonAdharDao adharDao;

	@PostMapping(value = "savePersonnAdhar")
	public Person savePersonAdharController(@RequestBody Person person) {

		return adharDao.savePersonAdharDao(person);
	}

	@GetMapping(value = "/getPersonById/{id}")
	public Person getPersonByIdController(@PathVariable(name = "id") int id) {

		Person person=adharDao.getPersonByIdDao(id);
		
		//System.out.println(person);
		
		return person;
	}
}
