package com.infosys.spring_boot_crud_with_mysql.one_to_one.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.infosys.spring_boot_crud_with_mysql.one_to_one.entity.Person;

public interface PersonRepository extends JpaRepository<Person, Integer>{

}
