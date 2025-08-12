package com.example.correcteurintelligent.domain;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "questions")
@Data
@NoArgsConstructor
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String text;

    private double maxScore;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GradingType gradingType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exam_id")
    private Exam exam;

    @ElementCollection
    @CollectionTable(name = "predefined_comments", joinColumns = @JoinColumn(name = "question_id"))
    @Column(name = "comment")
    private List<String> predefinedComments = new ArrayList<>();

    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Answer> answers = new ArrayList<>();

    public Question(String text, double maxScore, GradingType gradingType, Exam exam) {
        this.text = text;
        this.maxScore = maxScore;
        this.gradingType = gradingType;
        this.exam = exam;
    }
}
