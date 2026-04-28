package com.vucbe.ratelimiter.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vucbe.ratelimiter.model.ApiKey;

@Repository
public interface ApiKeyRepository extends JpaRepository<ApiKey,Long>{
	
	Optional<ApiKey> findByApiKey(String apiKey);

}
