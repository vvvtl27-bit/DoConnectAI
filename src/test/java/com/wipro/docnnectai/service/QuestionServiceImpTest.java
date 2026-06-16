package com.wipro.docnnectai.service;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.wipro.doconnectai.serviceimp.QuestionServiceImp;
import com.wipro.doconnectai.DTO.QuestionDTO;
import com.wipro.doconnectai.entity.Question;
import com.wipro.doconnectai.repository.QuestionRepository;
 
@ExtendWith(MockitoExtension.class)
public class QuestionServiceImpTest {
 
    @Mock
    private QuestionRepository questionRepository;
 
    @InjectMocks
    private QuestionServiceImp questionService;
 
    @Test
    public void testGetQuestionById() {
 
        Question question = new Question();
        question.setQuestionId(1L);
        question.setTitle("Spring Boot");
 
        when(questionRepository.findById(1L))
                .thenReturn(Optional.of(question));
 
        QuestionDTO result =questionService.getQuestionById(1L);
        assertEquals("Spring Boot", result.getTitle());
    }
}
 