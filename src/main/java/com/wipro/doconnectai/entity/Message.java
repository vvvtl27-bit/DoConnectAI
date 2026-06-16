package com.wipro.doconnectai.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
 
@Entity
@Table(name = "messages")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Message {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long messageId;
 
    @Column(length = 3000)
    private String content;
 
    private LocalDateTime sentAt;
 
    @ManyToOne
    @JoinColumn(name = "room_id")
    private ChatRoom chatRoom;
 
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User sender;
}