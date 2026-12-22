package com.api.gatewaySimulation.service;

import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class OrderService {
	public Map<String, Object> getOrders(){
		return Map.of("Service","Order Service", "message", "Orders fetched successfully");
	}
}
