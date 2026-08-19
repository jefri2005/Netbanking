package com.project.Netbanking.service;

import org.springframework.beans.factory.annotation.Autowired;  
import org.springframework.stereotype.Service;

import com.project.Netbanking.entity.User;
import com.project.Netbanking.repository.UserRepository;

@Service
public class UserService {

    @Autowired

 UserRepository repository;

    public User login(String username, String password) {
   return repository.login(username, password);
    }
    public String register(User user) {
    	if (user.getPhonenumber() == null ||!user.getPhonenumber().matches("^[6-9]\\d{9}$")) {
  return "Mobile number must be 10 digits and start with 6, 7, 8, or 9.";
    		}
    	   if (user.getEmail() == null ||!user.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
               return "Invalid email address.";
    			}
    	   if (user.getUsername() == null ||
    			    !user.getUsername().matches("^[A-Za-z0-9_]{5,15}$")) {
return "Username must be 5-15 characters and contain only letters, numbers, or underscore.";
    			}

           boolean result = repository.register(user);

           if (result) {
               return "Registration Successful";
           }

           return "Registration Failed";
}
    
}

