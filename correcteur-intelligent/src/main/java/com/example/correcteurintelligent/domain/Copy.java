package com.example.correcteurintelligent.domain;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "copies")
@Data
@NoArgsConstructor
public class Copy {

    public enum RecognitionStatus {
        PENDING_RECOGNITION,
        RECOGNIZED,
        VALIDATION_NEEDED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String filePath;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exam_id")
    private Exam exam;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    private Student student;

    @Enumerated(EnumType.STRING)
    private RecognitionStatus status;

    public Copy(String filePath, Exam exam) {
        this.filePath = filePath;
        this.exam = exam;
        this.status = RecognitionStatus.PENDING_RECOGNITION;
    }
}
