package com.example.correcteurintelligent.services;

import com.example.correcteurintelligent.domain.Answer;
import com.example.correcteurintelligent.domain.Copy;
import com.example.correcteurintelligent.domain.Question;
import com.example.correcteurintelligent.repository.AnswerRepository;
import com.example.correcteurintelligent.repository.CopyRepository;
import com.example.correcteurintelligent.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Service
public class CopyService {

    @Autowired
    private CopyRepository copyRepository;

    @Autowired
    private AnswerRepository answerRepository;

    @Autowired
    private QuestionRepository questionRepository;

    private final Path root = Paths.get("uploads");

    public void init() {
        try {
            Files.createDirectories(root);
        } catch (IOException e) {
            throw new RuntimeException("Could not initialize folder for upload!");
        }
    }

    public Copy saveCopy(MultipartFile file, Long examId) {
        try {
            // In a real app, you'd associate the copy with an exam
            Files.copy(file.getInputStream(), this.root.resolve(file.getOriginalFilename()));
            Copy copy = new Copy(file.getOriginalFilename(), null); // Exam is null for now
            return copyRepository.save(copy);
        } catch (Exception e) {
            throw new RuntimeException("Could not store the file. Error: " + e.getMessage());
        }
    }

    public List<Answer> getAnswersForQuestion(Long questionId) {
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found with id: " + questionId));
        return answerRepository.findAllByQuestion(question);
    }

    public Answer saveAnswer(Answer answer) {
        return answerRepository.save(answer);
    }
}
