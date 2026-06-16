package com.wipro.doconnectai.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
 
import com.wipro.doconnectai.DTO.QuestionDTO;
import com.wipro.doconnectai.serviceimp.QuestionServiceImp;
 
@RestController
@RequestMapping("/api/questions")
public class QuestionController {
 
    @Autowired
    private QuestionServiceImp questionService;
 
    @PostMapping
    public QuestionDTO createQuestion(@RequestBody QuestionDTO questionDTO) {
        return questionService.createQuestion(questionDTO);
    }
 
    @GetMapping
    public List<QuestionDTO> getAllQuestions() {
        return questionService.getAllQuestions();
    }
 
    @GetMapping("/{questionId}")
    public QuestionDTO getQuestionById(@PathVariable Long questionId) {
        return questionService.getQuestionById(questionId);
    }
 
    @DeleteMapping("/{questionId}")
    public String deleteQuestion(@PathVariable Long questionId) {
        questionService.deleteQuestion(questionId);
        return "Question Deleted Successfully";
    }
}