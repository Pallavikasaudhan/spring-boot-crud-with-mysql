package com.infosys.spring_boot_crud_with_mysql.one_to_one.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.infosys.spring_boot_crud_with_mysql.one_to_one.entity.Person;
import com.infosys.spring_boot_crud_with_mysql.one_to_one.repository.PersonRepository;

@Service
public class PersonAdharDao {

	@Autowired
	private PersonRepository personRepository;
	
	public Person savePersonAdharDao(Person person) {
		
		return personRepository.save(person);
	}
	
	public Person getPersonByIdDao(int id) {
		
		return personRepository.findById(id)
				.orElseThrow(()->new RuntimeException("person with given id not found "+id));
	}
}
