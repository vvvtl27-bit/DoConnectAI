package com.wipro.doconnectai.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.doconnectai.entity.ChatRoom;

public interface ChatRoomRepository extends JpaRepository<ChatRoom, Long> {
}