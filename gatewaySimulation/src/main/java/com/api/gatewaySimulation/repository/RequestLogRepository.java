package com.api.gatewaySimulation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.api.gatewaySimulation.entity.RequestLog;

public interface RequestLogRepository extends JpaRepository<RequestLog, Long>{

}
