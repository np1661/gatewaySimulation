package com.api.gatewaySimulation.service;

import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class ProductService {
	public Map<String, Object> getProducts(){
		return Map.of("Service","Product Service", "message", "Products fetched successfully");
	}
}
