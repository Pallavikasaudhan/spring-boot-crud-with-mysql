package com.infosys.spring_boot_crud_with_mysql.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String name;
	private String color;
	@Positive(message = "id should be positive")
	private Double price;
    @JsonFormat(pattern = "yyyy-MM-dd")
    @PastOrPresent(message = "mfd should be past or present")
	private LocalDate mfd;
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Future(message = "expd should be in future")
	private LocalDate expd;
}
