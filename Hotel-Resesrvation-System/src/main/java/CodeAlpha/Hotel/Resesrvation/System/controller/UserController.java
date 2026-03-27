package CodeAlpha.Hotel.Resesrvation.System.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import CodeAlpha.Hotel.Resesrvation.System.entity.User;
import CodeAlpha.Hotel.Resesrvation.System.service.UserService;

@RestController
public class UserController {
	
	@Autowired
	UserService userService;
	
	
	
	 @PostMapping("/createuser")
	    public User createUser(@RequestBody User user) {
	        return userService.createUser(user);
	        
	           }
	 
	 
	        @GetMapping("/getalluser")
	        public List<User> getAllUsers() {
	            return userService.getAllUsers();
	            
	        }
	            
	            @GetMapping("/getuserbyid/{id}")
	            public User getUserById(@PathVariable Long id ) {
	                return userService.getUserById(id);
	            }
	            
	            @PutMapping("/updatuserbyid/{id}")
	            public User updateUser(@PathVariable Long id, @RequestBody User user) {
	                return userService.updateUser(id, user);
	            }
	            
	            @DeleteMapping("/deleteuserbyid/{id}")
	            public String deleteUser(@PathVariable Long id) {
	                return userService.deleteUser(id);
	            }
	            
	            
	          

	     }
