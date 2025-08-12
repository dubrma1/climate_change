package com.example.correcteurintelligent.services;

import com.example.correcteurintelligent.domain.Answer;
import com.example.correcteurintelligent.domain.Exam;
import com.example.correcteurintelligent.domain.Student;
import com.example.correcteurintelligent.repository.ExamRepository;
import com.opencsv.CSVWriter;
import org.apache.commons.math3.stat.descriptive.DescriptiveStatistics;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.Writer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class StatisticsService {

    @Autowired
    private ExamRepository examRepository;

    public Map<String, Double> getExamStatistics(Long examId) {
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new RuntimeException("Exam not found with id: " + examId));

        List<Double> scores = exam.getQuestions().stream()
                .flatMap(q -> q.getAnswers().stream())
                .map(Answer::getScore)
                .collect(Collectors.toList());

        DescriptiveStatistics stats = new DescriptiveStatistics();
        scores.forEach(stats::addValue);

        Map<String, Double> statistics = new HashMap<>();
        statistics.put("mean", stats.getMean());
        statistics.put("median", stats.getPercentile(50));
        statistics.put("stddev", stats.getStandardDeviation());
        statistics.put("min", stats.getMin());
        statistics.put("max", stats.getMax());

        return statistics;
    }

    public void exportGradesToCsv(Long examId, Writer writer) throws IOException {
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new RuntimeException("Exam not found with id: " + examId));

        try (CSVWriter csvWriter = new CSVWriter(writer)) {
            // Header
            String[] header = {"Student Name", "Student Email", "Final Grade"};
            csvWriter.writeNext(header);

            // In a real app, you would have a more complex logic to calculate the final grade
            // and associate answers with students. This is a simplified version.
            Map<Student, Double> finalGrades = new HashMap<>(); // Simplified

            // This is a placeholder logic.
            // You would need to iterate through students of the course, get their copies for this exam,
            // sum the scores from the answers.
            // For now, let's write some dummy data.
            for (int i = 0; i < 5; i++) {
                String[] row = {"Student " + i, "student" + i + "@example.com", String.valueOf(Math.random() * 20)};
                csvWriter.writeNext(row);
            }
        }
    }
}
