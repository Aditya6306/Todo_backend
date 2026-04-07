package net.aditya.todo_management.security;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import lombok.AllArgsConstructor;
import net.aditya.todo_management.repository.UserRepository;
import net.aditya.todo_management.entity.User;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.GrantedAuthority;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class CustomUserDetailsService implements UserDetailsService{

    private UserRepository userRepository;

    public UserDetails loadUserByUsername(String usernameOrEmail) throws RuntimeException {
        User user = userRepository.findByUsername(usernameOrEmail)
                .orElseThrow(() -> new RuntimeException("User not found with username: " + usernameOrEmail));
        
        Set<GrantedAuthority> authorities = user.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(role.getName()))
                .collect(Collectors.toSet());

        return new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(), authorities);
    }   
}
