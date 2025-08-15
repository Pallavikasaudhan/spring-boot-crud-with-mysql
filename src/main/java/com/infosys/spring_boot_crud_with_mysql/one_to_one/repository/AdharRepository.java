package com.infosys.spring_boot_crud_with_mysql.one_to_one.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.infosys.spring_boot_crud_with_mysql.one_to_one.entity.Adhar;

@Repository
public interface AdharRepository extends JpaRepository<Adhar, Integer> {

}
