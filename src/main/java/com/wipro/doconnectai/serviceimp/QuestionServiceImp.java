package com.wipro.doconnectai.serviceimp;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.doconnectai.DTO.QuestionDTO;
import com.wipro.doconnectai.entity.Question;
import com.wipro.doconnectai.exceptions.ResourceNotFoundException;
import com.wipro.doconnectai.repository.QuestionRepository;
import com.wipro.doconnectai.service.QuestionService;
 
@Service
public class QuestionServiceImp implements QuestionService {
 
    @Autowired
    private QuestionRepository questionRepository;
 
    @Override
    public QuestionDTO createQuestion(
            QuestionDTO questionDTO) {
 
        Question question = new Question();
 
        question.setTitle(questionDTO.getTitle());
        question.setDescription(
                questionDTO.getDescription());
        question.setTag(questionDTO.getTag());
        question.setViews(questionDTO.getViews());
        
 
        Question savedQuestion =
                questionRepository.save(question);
 
        return convertToDTO(savedQuestion);
    }
 
    @Override
    public QuestionDTO getQuestionById(Long questionId) {
 
    	Question question = questionRepository.findById(questionId)
    		    .orElseThrow(() ->
    		    new ResourceNotFoundException("Question Not Found With ID : " + questionId));
 
        return convertToDTO(question);
    }
 
    @Override
    public List<QuestionDTO> getAllQuestions() {
 
        return questionRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
 
    @Override
    public QuestionDTO updateQuestion(
            Long questionId,
            QuestionDTO questionDTO) {
 
        Question question =
                questionRepository.findById(questionId)
                .orElse(null);
 
        if(question != null) {
 
            question.setTitle(questionDTO.getTitle());
            question.setDescription(
                    questionDTO.getDescription());
            question.setTag(questionDTO.getTag());
 
            return convertToDTO(
                    questionRepository.save(question));
        }
 
        return null;
    }
 
    @Override
    public void deleteQuestion(Long questionId) {
 
        questionRepository.deleteById(questionId);
    }
 
    private QuestionDTO convertToDTO(
            Question question) {
 
        if(question == null)
            return null;
 
        QuestionDTO dto = new QuestionDTO();
 
        dto.setQuestionId(question.getQuestionId());
        dto.setTitle(question.getTitle());
        dto.setDescription(question.getDescription());
        dto.setTag(question.getTag());
        dto.setViews(question.getViews());
       
 
        return dto;
    }


}