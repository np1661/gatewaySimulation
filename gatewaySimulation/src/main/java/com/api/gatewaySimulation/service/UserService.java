package com.api.gatewaySimulation.service;

import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class UserService {
	public Map<String, Object> getUsers(){
		return Map.of("Service","User Service", "message", "User fetched successfully");
	}
}
