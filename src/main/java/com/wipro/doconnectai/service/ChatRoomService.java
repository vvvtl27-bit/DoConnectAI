package com.wipro.doconnectai.service;

import java.util.List;

import com.wipro.doconnectai.DTO.ChatRoomDTO;

public interface ChatRoomService {
	 
    ChatRoomDTO createRoom(ChatRoomDTO roomDTO);
 
    List<ChatRoomDTO> getAllRooms();
 
    ChatRoomDTO getRoomById(Long roomId);
 
    void deleteRoom(Long roomId);
}
