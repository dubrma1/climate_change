package com.example.correcteurintelligent.repository;

import com.example.correcteurintelligent.domain.Answer;
import com.example.correcteurintelligent.domain.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnswerRepository extends JpaRepository<Answer, Long> {

    List<Answer> findAllByQuestion(Question question);
}
