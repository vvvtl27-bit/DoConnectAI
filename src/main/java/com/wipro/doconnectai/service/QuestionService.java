package com.wipro.doconnectai.service;

import java.util.List;

import com.wipro.doconnectai.DTO.QuestionDTO;

public interface QuestionService {

QuestionDTO createQuestion(QuestionDTO questionDTO);

QuestionDTO getQuestionById(Long questionId);

List<QuestionDTO> getAllQuestions();

QuestionDTO updateQuestion(Long questionId,
                           QuestionDTO questionDTO);

void deleteQuestion(Long questionId);
}

