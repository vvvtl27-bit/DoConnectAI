package com.wipro.doconnectai.controller;
 
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.wipro.doconnectai.DTO.LoginDTO;
import com.wipro.doconnectai.DTO.UserDTO;
import com.wipro.doconnectai.serviceimp.UserServiceImp;
 
@RestController
@RequestMapping("/api/users")
public class UserController {
 
    @Autowired
    private UserServiceImp userService;
 
    @PostMapping("/register")
    public UserDTO registerUser(@RequestBody UserDTO userDTO) {
        return userService.registerUser(userDTO);
    }
    
    @PostMapping("/login")
    public String login(@RequestBody LoginDTO loginDTO){
     
        return userService.login(loginDTO);
    }
 
    @GetMapping
    public List<UserDTO> getAllUsers() {
        return userService.getAllUsers();
    }
 
    @GetMapping("/{userId}")
    public UserDTO getUserById(@PathVariable Long userId) {
        return userService.getUserById(userId);
    }
 
    @DeleteMapping("/{userId}")
    public String deleteUser(@PathVariable Long userId) {
        userService.deleteUser(userId);
        return "User Deleted Successfully";
    }
}
 