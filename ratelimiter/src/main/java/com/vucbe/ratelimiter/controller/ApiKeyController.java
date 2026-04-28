package com.vucbe.ratelimiter.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vucbe.ratelimiter.model.ApiKey;
import com.vucbe.ratelimiter.repo.ApiKeyRepository;

@RestController
@RequestMapping("/apikeys")
@CrossOrigin(origins = "http://localhost:3000")
public class ApiKeyController {
	

    @Autowired
    private ApiKeyRepository repo;

    @PostMapping
    public ApiKey create(@RequestBody ApiKey key) {
        return repo.save(key);
    }

    @GetMapping
    public List<ApiKey> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ApiKey getById(@PathVariable Long id) {
        return repo.findById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public ApiKey update(@PathVariable Long id, @RequestBody ApiKey key) {
        key.setId(id);
        return repo.save(key);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }

}
