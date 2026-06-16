package com.wipro.doconnectai.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.doconnectai.entity.Answer;

public interface AnswerRepository extends JpaRepository<Answer, Long> {
}