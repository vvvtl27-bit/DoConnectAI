package com.wipro.docnnectai.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.wipro.doconnectai.serviceimp.AnswerServiceImp;
import com.wipro.doconnectai.DTO.AnswerDTO;
import com.wipro.doconnectai.entity.Answer;
import com.wipro.doconnectai.repository.AnswerRepository;
 
@ExtendWith(MockitoExtension.class)
public class AnswerServiceImpTest {
 
    @Mock
    private AnswerRepository answerRepository;
 
    @InjectMocks
    private AnswerServiceImp answerService;
 
    @Test
    public void testUpdateAnswer() {
 
        Answer answer = new Answer();
        answer.setAnswerId(1L);
        answer.setAnswerContent("JWT");
 
        when(answerRepository.findById(1L)).thenReturn(Optional.of(answer));
 
        AnswerDTO dto = new AnswerDTO();
        dto.setAnswerContent("JWT");
 
        AnswerDTO result =answerService.updateAnswer(1L, dto);
 
        assertEquals("JWT",result.getAnswerContent());
    }
}