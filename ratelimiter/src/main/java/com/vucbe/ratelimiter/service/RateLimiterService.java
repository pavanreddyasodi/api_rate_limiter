package com.vucbe.ratelimiter.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vucbe.ratelimiter.model.ApiKey;
import com.vucbe.ratelimiter.model.RequestLog;
import com.vucbe.ratelimiter.repo.ApiKeyRepository;
import com.vucbe.ratelimiter.repo.RequestLogRepository;

@Service
public class RateLimiterService {
	
	@Autowired
	private ApiKeyRepository apiKeyRepository;
	
	@Autowired
	private RequestLogRepository requestLogRepository;
	
	public boolean allowRequest(String apiKey, String endpoint) {

        ApiKey key = apiKeyRepository.findByApiKey(apiKey)
                .orElseThrow(() -> new RuntimeException("Invalid API Key"));

        LocalDateTime oneMinuteAgo = LocalDateTime.now().minusMinutes(1);

        long requestCount = requestLogRepository
                .countByApiKeyAndTimestampAfter(apiKey, oneMinuteAgo);

        if (requestCount >= key.getLimitPerMinute()) {
            return false;
        }

        RequestLog log = new RequestLog();
        log.setApiKey(apiKey);
        log.setEndpoint(endpoint);
        log.setTimestamp(LocalDateTime.now());

        requestLogRepository.save(log);

        return true;
    }
}
