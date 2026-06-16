package com.wipro.doconnectai.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
 
import com.wipro.doconnectai.DTO.ChatRoomDTO;
import com.wipro.doconnectai.serviceimp.ChatRoomServiceImp;
 
@RestController
@RequestMapping("/api/chatrooms")
public class ChatRoomController {
 
    @Autowired
    private ChatRoomServiceImp chatRoomService;
 
    @PostMapping
    public ChatRoomDTO createRoom(@RequestBody ChatRoomDTO roomDTO) {
        return chatRoomService.createRoom(roomDTO);
    }
 
    @GetMapping
    public List<ChatRoomDTO> getAllRooms() {
        return chatRoomService.getAllRooms();
    }
 
    @GetMapping("/{roomId}")
    public ChatRoomDTO getRoomById(@PathVariable Long roomId) {
        return chatRoomService.getRoomById(roomId);
    }
 
    @DeleteMapping("/{roomId}")
    public String deleteRoom(@PathVariable Long roomId) {
        chatRoomService.deleteRoom(roomId);
        return "Room Deleted Successfully";
    }
}