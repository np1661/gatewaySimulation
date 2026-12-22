package com.api.gatewaySimulation.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.gatewaySimulation.service.ProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

	private final ProductService service;
	
	@GetMapping
	public ResponseEntity<?> getProducts(){
		return ResponseEntity.ok(service.getProducts());
	}
}
