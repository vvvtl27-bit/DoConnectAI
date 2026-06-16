package com.wipro.docnnectai.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.wipro.doconnectai.serviceimp.MessageServiceImp;
import com.wipro.doconnectai.entity.Message;
import com.wipro.doconnectai.repository.MessageRepository;
 
@ExtendWith(MockitoExtension.class)
public class MessageServiceImpTest {
 
    @Mock
    private MessageRepository messageRepository;
 
    @InjectMocks
    private MessageServiceImp messageService;
 
    @Test
    public void testGetMessageById() {
 
        Message message = new Message();
        message.setMessageId(1L);
        message.setContent("Hello");
 
        when(messageRepository.findById(1L)).thenReturn(Optional.of(message));
 
        Message result =messageRepository.findById(1L).get();
 
        assertEquals("Hello",result.getContent());
    }
}