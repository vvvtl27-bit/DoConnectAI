package com.wipro.doconnectai.service;

import java.util.List;

import com.wipro.doconnectai.DTO.AnswerDTO;

public interface AnswerService {
	 
    AnswerDTO addAnswer(AnswerDTO answerDTO);
 
    List<AnswerDTO> getAnswersByQuestion(Long questionId);
 
    AnswerDTO updateAnswer(Long answerId,
                           AnswerDTO answerDTO);
 
    void deleteAnswer(Long answerId);
}
