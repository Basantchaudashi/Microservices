//package com.microservices.User.service.Controller;
//
//import java.util.List;
//import java.util.UUID;
//
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.microservices.User.service.Service.UserService;
//import com.microservices.User.service.entites.User;
//
//@RestController
//@RequestMapping("/users")
//public class Controller {
//	@Autowired
//	private UserService userService;
//	
//	@PostMapping
//	public ResponseEntity<User> createUser(@RequestBody User user){
//		
//		
//		 // Create User ID
//		User User1 = userService.SaveUser(user);
//		return ResponseEntity.status(HttpStatus.CREATED).body(User1);
//		
//		}
//	
//	//Create User by ID
//	@GetMapping("/{userId}")
//	public ResponseEntity<User> getSingleUser(@PathVariable String userId)
//	{
//		
//		User user = userService.getUser(userId);
//	return ResponseEntity.ok(user);
//	}
//	
//	
//	@GetMapping
//	public ResponseEntity<List<User>> getAllUser(){
//		List<User> allUser= userService.getAllUser();
//		return ResponseEntity.ok(allUser);
//		
//	}
//	
//	
//	
//
//}


package com.microservices.User.service.Controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.microservices.User.service.Service.UserService;
import com.microservices.User.service.entites.User;

@RestController
@RequestMapping("/users")
public class Controller {

    private static final Logger logger = LoggerFactory.getLogger(Controller.class);

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {

        logger.info("Create User API called");
        logger.info("User Data Received: {}", user);

        User user1 = userService.SaveUser(user);

        //logger.info("User Saved Successfully with ID: {}", user1.getUserId());

        return ResponseEntity.status(HttpStatus.CREATED).body(user1);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<User> getSingleUser(@PathVariable String userId) {

        logger.info("Fetching user with ID: {}", userId);

        User user = userService.getUser(userId);

        return ResponseEntity.ok(user);
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUser() {

        logger.info("Fetching all users");

        List<User> allUser = userService.getAllUser();

        return ResponseEntity.ok(allUser);
    }
}
