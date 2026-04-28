package com.vucbe.ratelimiter.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vucbe.ratelimiter.model.User;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {

}
