package com.api.gatewaySimulation.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.gatewaySimulation.service.LogService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/logs")
@RequiredArgsConstructor
public class LogController {
	private final LogService service;
	
	@GetMapping
	public ResponseEntity<?> getLogs(){
		return ResponseEntity.ok(service.getAll());
	}
}
