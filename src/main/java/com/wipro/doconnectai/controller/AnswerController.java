package com.wipro.doconnectai.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
 
import com.wipro.doconnectai.DTO.AnswerDTO;
import com.wipro.doconnectai.serviceimp.AnswerServiceImp;
 
@RestController
@RequestMapping("/api/answers")
public class AnswerController {
 
    @Autowired
    private AnswerServiceImp answerService;
 
    @PostMapping
    public AnswerDTO addAnswer(@RequestBody AnswerDTO answerDTO) {
        return answerService.addAnswer(answerDTO);
    }
 
    @GetMapping("/question/{questionId}")
    public List<AnswerDTO> getAnswersByQuestion(
            @PathVariable Long questionId) {
 
        return answerService.getAnswersByQuestion(questionId);
    }
 
    @PutMapping("/{answerId}")
    public AnswerDTO updateAnswer(
            @PathVariable Long answerId,
            @RequestBody AnswerDTO answerDTO) {
 
        return answerService.updateAnswer(answerId, answerDTO);
    }
 
    @DeleteMapping("/{answerId}")
    public String deleteAnswer(
            @PathVariable Long answerId) {
 
        answerService.deleteAnswer(answerId);
 
        return "Answer Deleted Successfully";
    }
}