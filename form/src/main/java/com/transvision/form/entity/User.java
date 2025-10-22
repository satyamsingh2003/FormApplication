package com.transvision.form.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Table(name = "Users")
@Data
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@NotBlank(message="Name is required")
	@Size(min = 3, message = "Name must be atleast 3 characters")
	private String name;
	@NotNull(message = "Age is Required")
	private int age;
	@NotBlank(message = "Mobile is Required")
	@Pattern(regexp = "^[7-9]\\d{9}$", message = "Invalid mobile number")
	private String mobile;
	@NotBlank(message = "Location is Required")
	private String location;
	@NotBlank(message = "City is Required")
	private String city;
	@NotBlank(message = "Gender is required")
	private String gender;
	

}
