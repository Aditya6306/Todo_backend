package net.aditya.todo_management.exception;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Setter
public class ErrorDetails {
    private LocalDateTime timestamp;
    private String message;
    private String details;


}
