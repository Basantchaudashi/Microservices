package com.microservices.User.service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.microservices.User.service.entites.User;

public interface UserRepository extends JpaRepository<User,String> {
	
	

}
