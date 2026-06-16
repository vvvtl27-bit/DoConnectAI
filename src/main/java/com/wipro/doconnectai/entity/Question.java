package com.wipro.doconnectai.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
 
@Entity
@Table(name = "questions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Question {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long questionId;
 
    private String title;
 
    @Column(length = 500)
    private String description;
 
    private String tag;
 
    private LocalDateTime createdAt;
 
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
 
    private Integer views;
    private Integer votes;
 
   
}