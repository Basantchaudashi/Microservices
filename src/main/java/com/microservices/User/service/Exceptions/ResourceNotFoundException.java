package com.microservices.User.service.Exceptions;

public class ResourceNotFoundException extends RuntimeException{
	
	  public ResourceNotFoundException()
	  {
		  super("Resource Not Found Exception");
	  }
    
	  
	  public ResourceNotFoundException(String message) {
		  super(message);
	  }
	  
}
