package com.wipro.docnnectai.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.wipro.doconnectai.serviceimp.UserServiceImp;
import com.wipro.doconnectai.DTO.UserDTO;
import com.wipro.doconnectai.entity.User;
import com.wipro.doconnectai.repository.UserRepository;
 
@ExtendWith(MockitoExtension.class)
public class UserServiceImpTest {
 
    @Mock
    private UserRepository userRepository;
 
    @InjectMocks
    private UserServiceImp userService;
 
    @Test
    public void testGetUserById() {
 
        User user = new User();
        user.setUserId(1L);
        user.setUsername("Vinoth");
 
        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));
 
        UserDTO result = userService.getUserById(1L);
 
        assertEquals("Vinoth",
                result.getUsername());
    }
}