package com.api.gatewaySimulation.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.api.gatewaySimulation.entity.RequestLog;
import com.api.gatewaySimulation.repository.RequestLogRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LogService {
	private final RequestLogRepository repository;
	
	public void save(String path, String method, int status) {
		RequestLog log = RequestLog.builder()
				.requestPath(path)
				.method(method)
				.timestamp(LocalDateTime.now())
				.status(status)
				.build();
		
		repository.save(log);
	}
	
	public List<RequestLog> getAll() {
        return repository.findAll();
    }
	
}
