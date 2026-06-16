package com.wipro.doconnectai.exceptions;
 
import java.time.LocalDateTime;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
 
public class ErrorResponse {
 
    private String message;
    private int status;
    private LocalDateTime timestamp;
    
}