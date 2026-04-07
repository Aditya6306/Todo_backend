package net.aditya.todo_management.repository;
// import java.lang.classfile.ClassFile.Option;

import org.springframework.data.jpa.repository.JpaRepository;
import net.aditya.todo_management.entity.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    Boolean existsByEmail(String email);
    Optional<User> findByUsernameOrEmail(String username, String email);
    Boolean existsByUsername(String username);
}
