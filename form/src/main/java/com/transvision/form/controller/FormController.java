package com.transvision.form.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.transvision.form.entity.User;
import com.transvision.form.repository.UserRepository;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequestMapping("/")
@Controller
@RequiredArgsConstructor
public class FormController {
	private final UserRepository userRepository;
	@GetMapping("/showForm")
	public String showForm() {
		return "form";
	}
	
	@PostMapping("/submit")
	public ResponseEntity<?> register(@Valid @RequestBody User user,BindingResult result){
		if(result.hasErrors())
		{
			Map<String,String> errors = new HashMap<String, String>();
			for(FieldError error : result.getFieldErrors()) {
				errors.put(error.getField(), error.getDefaultMessage());
			}
			return ResponseEntity.badRequest().body(errors);
		}
		userRepository.save(user);
		return ResponseEntity.ok("Registration Successful");
		
	}
}
