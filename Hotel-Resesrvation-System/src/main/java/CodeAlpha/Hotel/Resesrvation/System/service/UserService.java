package CodeAlpha.Hotel.Resesrvation.System.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import CodeAlpha.Hotel.Resesrvation.System.entity.Role;
import CodeAlpha.Hotel.Resesrvation.System.entity.User;
import CodeAlpha.Hotel.Resesrvation.System.repository.RoleRepository;
import CodeAlpha.Hotel.Resesrvation.System.repository.UserRepository;


@Service
public class UserService {
	
	@Autowired
	UserRepository userRepository;
	@Autowired
	RoleRepository roleRepository;
	
	 
	 public User createUser(User user) {
	        // Fetch roles from the database
	        Set<Role> roles = new HashSet<>();
	        for (Role role : user.getRoles()) {
	            Role existingRole = roleRepository.findById(role.getId())
	                .orElseThrow(() -> new RuntimeException("Role not found: " + role.getId()));
	            roles.add(existingRole);
	        }

	        // Assign fetched roles
	        user.setRoles(roles);

	        // Save user
	        return userRepository.save(user);
	    }
	
	
	public List<User> getAllUsers() {
	  return userRepository.findAll();
	}
	

	public User getUserById(Long id) {
		return userRepository.findById(id).get();
	}

	public User updateUser(Long id, User user) {
		
		 User existingUser = userRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("User not found"));

	        existingUser.setName(user.getName());
	        existingUser.setEmail(user.getEmail());
	        existingUser.setPassword(user.getPassword());
	        

	        return userRepository.save(existingUser);
	    }
	
	
	public String deleteUser(Long id) {
        userRepository.deleteById(id);
        return "User deleted successfully";
    }
	}

	
	

	
	
	

