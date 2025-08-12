package com.example.correcteurintelligent.services;

import com.example.correcteurintelligent.domain.Exam;
import com.example.correcteurintelligent.domain.Question;
import com.example.correcteurintelligent.repository.ExamRepository;
import com.example.correcteurintelligent.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ExamService {

    @Autowired
    private ExamRepository examRepository;

    @Autowired
    private QuestionRepository questionRepository;

    public Optional<Exam> findExamById(Long id) {
        return examRepository.findById(id);
    }

    public Exam saveExam(Exam exam) {
        return examRepository.save(exam);
    }

    public Question addQuestionToExam(Long examId, Question question) {
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new RuntimeException("Exam not found with id: " + examId));
        question.setExam(exam);
        return questionRepository.save(question);
    }
}
