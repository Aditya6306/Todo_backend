package net.aditya.todo_management.utils;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class PasswordEncoderimpl {
    public static void main(String[] args) {
        
        PasswordEncoder encoder = new BCryptPasswordEncoder();
        System.out.println(encoder.encode("abc"));
        System.out.println(encoder.encode("pqr"));
    }
}
