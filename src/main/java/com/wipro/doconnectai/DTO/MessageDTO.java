package com.wipro.doconnectai.DTO;



import lombok.*;
import java.time.LocalDateTime;
 
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MessageDTO {
 
    private Long messageId;
    private String content;
    private LocalDateTime sentAt;
    private Long roomId;
    private Long senderId;
}