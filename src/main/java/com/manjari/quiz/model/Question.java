package com.manjari.quiz.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "questions")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 1000)
    private String questionText;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private QuestionType questionType;

    // For MCQ - store options as pipe-separated: "Java|Python|C++|JavaScript"
    @Column(length = 1000)
    private String options;

    @Column(nullable = false)
    private String correctAnswer;

    @Builder.Default
    @Column(nullable = false)
    private Integer marks = 1;

    @Builder.Default
    @Column(nullable = false)
    private Integer orderIndex = 0;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quiz_id", nullable = false)
    private Quiz quiz;

    public enum QuestionType {
        MCQ,           // Multiple choice - 4 options
        TRUE_FALSE,    // True or False
        SHORT_ANSWER,  // Short text answer
        MULTI_SELECT   // Multiple correct answers
    }

    public String[] getOptionArray() {
        if (options != null && !options.isEmpty()) {
            return options.split("\\|");
        }
        return new String[]{};
    }
}
