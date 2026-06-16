package com.wipro.doconnectai.serviceimp;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.doconnectai.DTO.AnswerDTO;
import com.wipro.doconnectai.entity.Answer;
import com.wipro.doconnectai.exceptions.ResourceNotFoundException;
import com.wipro.doconnectai.repository.AnswerRepository;
import com.wipro.doconnectai.service.AnswerService;
 
@Service
public class AnswerServiceImp implements AnswerService {
 
    @Autowired
    private AnswerRepository answerRepository;
 
    @Override
    public AnswerDTO addAnswer(AnswerDTO answerDTO) {
 
        Answer answer = new Answer();
 
        answer.setAnswerContent(answerDTO.getAnswerContent());
 
        answer.setAiGenerated(answerDTO.isAiGenerated());
 
 
        Answer savedAnswer = answerRepository.save(answer);
 
        return convertToDTO(savedAnswer);
    }
 
    @Override
    public List<AnswerDTO> getAnswersByQuestion(Long questionId) {
 
        return answerRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
 
    @Override
    public AnswerDTO updateAnswer(Long answerId,AnswerDTO answerDTO) {
 
    	Answer answer = answerRepository.findById(answerId).orElseThrow(() ->
    		        new ResourceNotFoundException("Answer Not Found With ID : " + answerId));
 
        if(answer != null) {
 
            answer.setAnswerContent(answerDTO.getAnswerContent());
 

 
            return convertToDTO(answerRepository.save(answer));
        }
 
        return null;
    }
 
    @Override
    public void deleteAnswer(Long answerId) {
 
        answerRepository.deleteById(answerId);
    }
 
    private AnswerDTO convertToDTO(Answer answer) {
 
        if(answer == null)
            return null;
 
        AnswerDTO dto = new AnswerDTO();
 
        dto.setAnswerId(answer.getAnswerId());
        dto.setAnswerContent(answer.getAnswerContent());
        dto.setAiGenerated(answer.isAiGenerated());
   
        return dto;
    }
}