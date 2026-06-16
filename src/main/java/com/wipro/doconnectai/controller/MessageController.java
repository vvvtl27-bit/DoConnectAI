package com.wipro.doconnectai.controller;
 
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
 
import com.wipro.doconnectai.DTO.MessageDTO;
import com.wipro.doconnectai.serviceimp.MessageServiceImp;
 
@RestController
@RequestMapping("/api/messages")
public class MessageController {
 
    @Autowired
    private MessageServiceImp messageService;
 
    @PostMapping
    public MessageDTO sendMessage(@RequestBody MessageDTO messageDTO) {
        return messageService.sendMessage(messageDTO);
    }
 
    @GetMapping("/room/{roomId}")
    public List<MessageDTO> getMessagesByRoom(
            @PathVariable Long roomId) {
 
        return messageService.getMessagesByRoom(roomId);
    }
 
    @DeleteMapping("/{messageId}")
    public String deleteMessage(
            @PathVariable Long messageId) {
 
        messageService.deleteMessage(messageId);
 
        return "Message Deleted Successfully";
    }
}