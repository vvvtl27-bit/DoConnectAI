package com.wipro.doconnectai.DTO;

import lombok.*;
import java.time.LocalDateTime;
 
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnswerDTO {
 
    private Long answerId;
    private String answerContent;
    private boolean aiGenerated;
    private LocalDateTime createdAt;
    private Long questionId;
    private Long userId;
    
}