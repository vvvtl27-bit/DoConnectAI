package com.wipro.doconnectai.serviceimp;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.doconnectai.DTO.MessageDTO;
import com.wipro.doconnectai.entity.Message;
import com.wipro.doconnectai.exceptions.ResourceNotFoundException;
import com.wipro.doconnectai.repository.MessageRepository;
import com.wipro.doconnectai.service.MessageService;
 
@Service
public class MessageServiceImp implements MessageService {
 
    @Autowired
    private MessageRepository messageRepository;
 
    @Override
    public MessageDTO sendMessage(MessageDTO messageDTO) {
 
        Message message = new Message();
 
        message.setContent(messageDTO.getContent());
 
        Message savedMessage =messageRepository.save(message);
 
        return convertToDTO(savedMessage);
    }
 
    @Override
    public List<MessageDTO> getMessagesByRoom(
            Long roomId) {
 
        return messageRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        
    }
 
    @Override
    public void deleteMessage(Long messageId) {
     
        Message message = messageRepository.findById(messageId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Message Not Found With ID : " + messageId));
     
        messageRepository.delete(message);
    }
 
    private MessageDTO convertToDTO(Message message) {
 
        if(message == null)
            return null;
 
        MessageDTO dto = new MessageDTO();
 
        dto.setMessageId(message.getMessageId());
 
        dto.setContent(message.getContent());
 
        return dto;
    }
}