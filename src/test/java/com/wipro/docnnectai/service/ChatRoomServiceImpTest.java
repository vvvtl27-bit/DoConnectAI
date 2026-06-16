package com.wipro.docnnectai.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.wipro.doconnectai.serviceimp.ChatRoomServiceImp;
import com.wipro.doconnectai.DTO.ChatRoomDTO;
import com.wipro.doconnectai.entity.ChatRoom;
import com.wipro.doconnectai.repository.ChatRoomRepository;
 
@ExtendWith(MockitoExtension.class)
public class ChatRoomServiceImpTest {
 
    @Mock
    private ChatRoomRepository chatRoomRepository;
 
    @InjectMocks
    private ChatRoomServiceImp chatRoomService;
 
    @Test
    public void testGetRoomById() {
 
        ChatRoom room = new ChatRoom();
        room.setRoomId(1L);
        room.setRoomName("Java Room");
 
        when(chatRoomRepository.findById(1L)).thenReturn(Optional.of(room));
 
        ChatRoomDTO result =chatRoomService.getRoomById(1L);
 
        assertEquals("Java Room",result.getRoomName());
    }
}