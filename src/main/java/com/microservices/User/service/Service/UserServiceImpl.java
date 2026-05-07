package com.microservices.User.service.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.microservice.Rating.entity.Rating;
import com.microservices.User.service.Exceptions.ResourceNotFoundException;
import com.microservices.User.service.entites.User;
import com.microservices.User.service.repository.UserRepository;

import jakarta.el.LambdaExpression;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Service
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;
	
	@Override
	
	public User SaveUser(User user) {
		
		/*
		 * String randomUserID = UUID.randomUUID().toString();
		 * user.setUserId(randomUserID);
		 */
		 
		 
		 
		// TODO Auto-generated method stub
		return userRepository.save(user);
	}

	@Override
	public List<User> getAllUser() {
		// TODO Auto-generated method stub
		return userRepository.findAll();
	}

	@Override
	public User getUser(String userID) {
		// TODO Auto-generated method stub
		userRepository.findById(userID).orElseThrow (() -> new ResourceNotFoundException("User with given ID not FOund"+userID));
		
		Rating[] ratingOfUser = RestTemplate.getForObject(url:"http://localhost:8082/ratings/users"+User.getUserId(),ArrayList.class);
		
		List<Rating> ratingList=ratingOfUser.stream().map(ratingOfUser ->{
			//api call to hotel service to get the hotel
			//set the hotel to rating
			//return the rating
			
			return rating;
		}).collect(Collectors.toList());
		user.SetRatings(ratingsList);
	}

}
