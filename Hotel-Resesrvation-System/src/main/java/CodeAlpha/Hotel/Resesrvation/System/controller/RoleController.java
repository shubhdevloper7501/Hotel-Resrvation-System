package CodeAlpha.Hotel.Resesrvation.System.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import CodeAlpha.Hotel.Resesrvation.System.entity.Role;
import CodeAlpha.Hotel.Resesrvation.System.service.RoleService;

@RestController
public class RoleController {
	
	@Autowired
	RoleService roleService;
	
	
	 @PostMapping("/rolecreate")
	    public Role createRole(@RequestBody Role role) {
	        return roleService.createRole(role);
	    }

	    @GetMapping("/rolebyid/{id}")
	    public Role getRoleById(@PathVariable Long id) {
	        return roleService.getRoleById(id);
	    }

	    @GetMapping("/all")
	    public List<Role> getAllRoles() {
	        return roleService.getAllRoles();
	    }

	    @DeleteMapping("/delete/{id}")
	    public void deleteRole(@PathVariable Long id) {
	        roleService.deleteRole(id);
	    }

}
