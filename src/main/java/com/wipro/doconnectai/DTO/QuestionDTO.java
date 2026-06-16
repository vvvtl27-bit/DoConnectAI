package com.wipro.doconnectai.DTO;

import lombok.*;
import java.time.LocalDateTime;
 
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionDTO {
 
    private Long questionId;
    private String title;
    private String description;
    private String tag;
    private LocalDateTime createdAt;
    private Long userId;
    private Integer views;
    private Integer votes;
   
}