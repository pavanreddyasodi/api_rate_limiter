package com.vucbe.ratelimiter.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vucbe.ratelimiter.service.RateLimiterService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class TestController {
	
	
	 @Autowired
	    private RateLimiterService rateLimiterService;

	    @GetMapping("/data")
	    public String getData(@RequestHeader("API-KEY") String apiKey) {

	        boolean allowed = rateLimiterService.allowRequest(apiKey, "/api/data");

	        if (!allowed) {
	            return "Too Many Requests";
	        }

	        return "Request Successful";
	    }

}
