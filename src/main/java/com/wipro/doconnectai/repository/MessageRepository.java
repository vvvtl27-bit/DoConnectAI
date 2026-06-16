package com.wipro.doconnectai.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.doconnectai.entity.Message;

public interface MessageRepository extends JpaRepository<Message, Long> {
	
}
