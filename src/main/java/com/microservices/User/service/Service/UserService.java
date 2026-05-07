package com.microservices.User.service.Service;

import java.util.List;

import com.microservices.User.service.entites.User;

public interface UserService {
	//To create user
	User SaveUser(User user);
	
	//To Get all Users
	
	List<User> getAllUser();
	
	//To get ID user
	
	User getUser(String userID);
	
	

}
