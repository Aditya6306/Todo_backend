package net.aditya.todo_management.service;
import net.aditya.todo_management.dto.RegisterDto;
import net.aditya.todo_management.dto.LoginDto;

public interface AuthService {
    String register(RegisterDto registerDto);

    String login(LoginDto loginDto);
}
