package com.vucbe.ratelimiter.repo;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vucbe.ratelimiter.model.RequestLog;

@Repository
public interface RequestLogRepository extends JpaRepository<RequestLog,Long>{
	
	Long countByApiKeyAndTimestampAfter(String apiKey, LocalDateTime time);

}
