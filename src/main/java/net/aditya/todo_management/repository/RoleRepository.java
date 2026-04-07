package net.aditya.todo_management.repository;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import net.aditya.todo_management.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByName(String name);
    
}
