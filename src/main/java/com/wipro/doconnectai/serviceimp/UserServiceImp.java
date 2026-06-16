package com.wipro.doconnectai.serviceimp;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.wipro.doconnectai.DTO.LoginDTO;
import com.wipro.doconnectai.DTO.UserDTO;
import com.wipro.doconnectai.entity.User;
import com.wipro.doconnectai.exceptions.ResourceNotFoundException;
import com.wipro.doconnectai.repository.UserRepository;
import com.wipro.doconnectai.service.JwtUtil;
import com.wipro.doconnectai.service.UserService;
 
@Service
public class UserServiceImp implements UserService {
 
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtUtil jwtUtil;
 
    @Override
    public UserDTO registerUser(UserDTO userDTO) {
 
        User user = new User();
 
        user.setUsername(userDTO.getUsername());
        user.setEmail(userDTO.getEmail());
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        user.setRole(userDTO.getRole());
        User savedUser = userRepository.save(user);
 
        return convertToDTO(savedUser);
    }
    
    @Override
    public String login(LoginDTO loginDTO) {
     
        User user = userRepository
                .findByEmail(loginDTO.getEmail())
                .orElse(null);
     
        if(user == null) {
            return "User Not Found";
        }
     
        if(passwordEncoder.matches(loginDTO.getPassword(),user.getPassword())) {
     
            return jwtUtil.generateToken(user.getEmail());
        }
     
        return "Invalid Password";
    }
 
    @Override
    public UserDTO getUserById(Long userId) {
 
    	User user = userRepository.findById(userId)
    		    .orElseThrow(() ->
    		    new ResourceNotFoundException( "User Not Found With ID : " + userId));
 
        return convertToDTO(user);
    }
 
    @Override
    public List<UserDTO> getAllUsers() {
 
        return userRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
 
    @Override
    public UserDTO updateUser(Long userId, UserDTO userDTO) {
 
        User user = userRepository.findById(userId)
                .orElse(null);
 
        if(user != null) {
 
            user.setUsername(userDTO.getUsername());
            user.setEmail(userDTO.getEmail());
            user.setRole(userDTO.getRole());
            
 
            return convertToDTO(
                    userRepository.save(user));
        }
 
        return null;
    }
 
    @Override
    public void deleteUser(Long userId) {
 
        userRepository.deleteById(userId);
    }
 
    private UserDTO convertToDTO(User user) {
 
        if(user == null)
            return null;
 
        UserDTO dto = new UserDTO();
 
        dto.setUserId(user.getUserId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
   
 
        return dto;
    }
}