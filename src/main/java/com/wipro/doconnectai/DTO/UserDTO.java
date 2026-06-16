package com.wipro.doconnectai.DTO;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
 
    private Long userId;
    private String username;
    private String email;
    private String role;
	public String  Password;
    
}