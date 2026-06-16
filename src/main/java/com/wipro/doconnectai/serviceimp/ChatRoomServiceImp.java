package com.wipro.doconnectai.serviceimp;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.doconnectai.DTO.ChatRoomDTO;
import com.wipro.doconnectai.entity.ChatRoom;
import com.wipro.doconnectai.exceptions.ResourceNotFoundException;
import com.wipro.doconnectai.repository.ChatRoomRepository;
import com.wipro.doconnectai.service.ChatRoomService;
 
@Service
public class ChatRoomServiceImp implements ChatRoomService {
 
    @Autowired
    private ChatRoomRepository chatRoomRepository;
 
    @Override
    public ChatRoomDTO createRoom(
            ChatRoomDTO roomDTO) {
 
        ChatRoom room = new ChatRoom();
 
        room.setRoomName(roomDTO.getRoomName());
        room.setDescription(
                roomDTO.getDescription());
 
        ChatRoom savedRoom =
                chatRoomRepository.save(room);
 
        return convertToDTO(savedRoom);
    }
 
    @Override
    public List<ChatRoomDTO> getAllRooms() {
 
        return chatRoomRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
 
    @Override
    public ChatRoomDTO getRoomById(
            Long roomId) {
 
    	ChatRoom room =
    		    chatRoomRepository.findById(roomId).orElseThrow(() ->
    		        new ResourceNotFoundException("Chat Room Not Found With ID : " + roomId));
 
        return convertToDTO(room);
    }
 
    @Override
    public void deleteRoom(Long roomId) {
 
        chatRoomRepository.deleteById(roomId);
    }
 
    private ChatRoomDTO convertToDTO(
            ChatRoom room) {
 
        if(room == null)
            return null;
 
        ChatRoomDTO dto = new ChatRoomDTO();
 
        dto.setRoomId(room.getRoomId());
        dto.setRoomName(room.getRoomName());
        dto.setDescription(
                room.getDescription());
 
        return dto;
    }
}