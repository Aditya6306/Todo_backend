package net.aditya.todo_management.service.impl;
import net.aditya.todo_management.dto.RegisterDto;
import net.aditya.todo_management.exception.ResourceNotFoundException;
import net.aditya.todo_management.exception.TodoAPIException;
import net.aditya.todo_management.service.AuthService;
import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import net.aditya.todo_management.repository.UserRepository;
import net.aditya.todo_management.repository.RoleRepository;

import org.springframework.http.HttpStatus;
import net.aditya.todo_management.dto.LoginDto;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import net.aditya.todo_management.entity.User;
import net.aditya.todo_management.entity.Role;

import java.security.Security;
import java.util.HashSet;
import java.util.Set;
import java.util.Optional;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;


@Service
@AllArgsConstructor
public class AuthServiceImpl implements AuthService{

    private UserRepository userRepository;
    private RoleRepository roleRepository;
    private PasswordEncoder passwordEncoder;
    private AuthenticationManager authenticationManager;
    
    @Override
    public String register(RegisterDto registerDto) {
        
        
         // Check if the username or email already exists
        if(userRepository.existsByUsername(registerDto.getUsername())){
            throw new TodoAPIException(HttpStatus.BAD_REQUEST, "Username is already taken!");
        }

        if(userRepository.existsByEmail(registerDto.getEmail())){
            throw new TodoAPIException(HttpStatus.BAD_REQUEST, "Email is already in use!");
        }

        User user = new User();
        user.setName(registerDto.getName());
        user.setUsername(registerDto.getUsername());
        user.setEmail(registerDto.getEmail());
        user.setPassword(passwordEncoder.encode(registerDto.getPassword()));

        Set<Role> roles = new HashSet<>();
        Role userRole = roleRepository.findByName("ROLE_USER");
        roles.add(userRole);
        user.setRoles(roles);
        userRepository.save(user);


        return "User registered successfully!";
    }


    @Override
    public String login(LoginDto loginDto) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                loginDto.getUsernameOrEmail(),
                loginDto.getPassword()
            )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        return "User logged in successfully!";
    }

}
