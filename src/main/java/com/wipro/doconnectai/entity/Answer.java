package com.wipro.doconnectai.entity;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
 
@Entity
//@Table(name = "answers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Answer {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long answerId;
 
    @Column(length = 5000)
    private String answerContent;
 
    private boolean aiGenerated;
 
    private LocalDateTime createdAt;
 
    @ManyToOne
    @JoinColumn(name = "question_id")
    private Question question;
 
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
 
    
}