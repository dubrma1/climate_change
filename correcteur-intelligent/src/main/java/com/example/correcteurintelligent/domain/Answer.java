package com.example.correcteurintelligent.domain;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "answers")
@Data
@NoArgsConstructor
public class Answer {

    public enum NotableStatus {
        NONE,
        EXCELLENT,
        POOR
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double score;

    @ElementCollection
    @CollectionTable(name = "answer_comments", joinColumns = @JoinColumn(name = "answer_id"))
    @Column(name = "comment")
    private List<String> comments = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id")
    private Question question;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "copy_id")
    private Copy copy;

    @Enumerated(EnumType.STRING)
    private NotableStatus notableStatus = NotableStatus.NONE;

    public Answer(Question question, Copy copy) {
        this.question = question;
        this.copy = copy;
    }
}
