package CodeAlpha.Hotel.Resesrvation.System.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import CodeAlpha.Hotel.Resesrvation.System.entity.Role;
import CodeAlpha.Hotel.Resesrvation.System.repository.RoleRepository;

@Service
public class RoleService {
	
	@Autowired
	RoleRepository  roleRepository;

	
	
	
	public Role createRole(Role role) {
        return roleRepository.save(role);
    }

    public Role getRoleById(Long id) {
        return roleRepository.findById(id).orElse(null);
    }

    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    public void deleteRole(Long id) {
        roleRepository.deleteById(id);
    }
}
