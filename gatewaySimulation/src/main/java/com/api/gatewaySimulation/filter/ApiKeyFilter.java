package com.api.gatewaySimulation.filter;

import java.io.IOException;

import org.springframework.stereotype.Component;

import com.api.gatewaySimulation.service.LogService;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ApiKeyFilter implements Filter{
	
	private final LogService logService;

	@Override
	public void doFilter(ServletRequest request, ServletResponse response,FilterChain chain) throws IOException, ServletException{
		
		HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String apiKey = req.getHeader("X-API-KEY");
        
        if (apiKey == null || apiKey.isBlank()){
            res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            logService.save(req.getRequestURI(), req.getMethod(), 401);
            return;
        }
        
        chain.doFilter(request, response);
        
        logService.save(req.getRequestURI(), req.getMethod(), res.getStatus());
	}
}
