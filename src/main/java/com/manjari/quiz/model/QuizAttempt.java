package com.manjari.quiz.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "quiz_attempts")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class QuizAttempt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quiz_id", nullable = false)
    private Quiz quiz;

    @Builder.Default
    @Column(nullable = false)
    private Integer score = 0;

    @Builder.Default
    @Column(nullable = false)
    private Integer totalMarks = 0;

    @Builder.Default
    @Column(nullable = false)
    private Integer timeTakenSeconds = 0;

    @Builder.Default
    @Column(nullable = false)
    private Integer correctAnswers = 0;

    @Builder.Default
    @Column(nullable = false)
    private Integer totalQuestions = 0;

    @Builder.Default
    @Column(nullable = false)
    private LocalDateTime attemptedAt = LocalDateTime.now();

    @Builder.Default
    @Column(nullable = false)
    private Boolean completed = false;

    public double getPercentage() {
        if (totalMarks == 0) return 0;
        return Math.round((score * 100.0 / totalMarks) * 10.0) / 10.0;
    }

    public String getGrade() {
        double pct = getPercentage();
        if (pct >= 90) return "A+";
        if (pct >= 80) return "A";
        if (pct >= 70) return "B";
        if (pct >= 60) return "C";
        if (pct >= 50) return "D";
        return "F";
    }
}
