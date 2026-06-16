package com.wipro.doconnectai.DTO;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor 
public class ChatRoomDTO {
 
    private Long roomId;
    private String roomName;
    private String description;
}