package CodeAlpha.Hotel.Resesrvation.System.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import CodeAlpha.Hotel.Resesrvation.System.entity.Role;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long>{

}
