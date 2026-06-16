package com.wipro.doconnectai.entity;

import jakarta.persistence.*;
import lombok.*;
 
@Entity
//@Table(name = "chat_rooms")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChatRoom {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long roomId;
 
    private String roomName;
 
    private String description;
}
