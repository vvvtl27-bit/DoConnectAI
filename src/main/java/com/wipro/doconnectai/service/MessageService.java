package com.wipro.doconnectai.service;

import java.util.List;

import com.wipro.doconnectai.DTO.MessageDTO;

public interface MessageService {
	 
    MessageDTO sendMessage(MessageDTO messageDTO);
 
    List<MessageDTO> getMessagesByRoom(Long roomId);
 
    void deleteMessage(Long messageId);
}
 