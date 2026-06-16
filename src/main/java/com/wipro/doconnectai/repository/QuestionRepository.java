package com.wipro.doconnectai.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.doconnectai.entity.Question;

public interface QuestionRepository extends JpaRepository<Question, Long> {
}