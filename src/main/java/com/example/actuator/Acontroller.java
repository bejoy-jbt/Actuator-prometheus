package com.example.actuator;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class Acontroller {
	
	
	@GetMapping("/h1")
	public ResponseEntity<String> f1(){
		return ResponseEntity.ok("hello from actuator");
	}
}
