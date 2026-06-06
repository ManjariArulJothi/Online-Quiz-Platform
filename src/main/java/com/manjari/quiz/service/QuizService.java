package com.manjari.quiz.service;


import com.manjari.quiz.model.*;
import com.manjari.quiz.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@RequiredArgsConstructor
public class QuizService {

    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;
    private final QuizAttemptRepository attemptRepository;
    private final UserRepository userRepository;

    public List<Quiz> getAllActiveQuizzes() {
        return quizRepository.findByActiveTrue();
    }

    public Quiz getQuizById(Long id) {
        return quizRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));
    }

    public List<Question> getQuestionsByQuiz(Long quizId) {
        return questionRepository.findByQuizIdOrderByOrderIndex(quizId);
    }

    @Transactional
    public QuizAttempt submitQuiz(Long quizId, String username, Map<String, String> answers, int timeTaken) {
        Quiz quiz = getQuizById(quizId);
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Question> questions = getQuestionsByQuiz(quizId);
        int score = 0;
        int totalMarks = 0;
        int correct = 0;

        for (Question q : questions) {
            totalMarks += q.getMarks();
            String submitted = answers.get("q_" + q.getId());
            if (submitted != null && submitted.trim().equalsIgnoreCase(q.getCorrectAnswer().trim())) {
                score += q.getMarks();
                correct++;
            }
        }

        QuizAttempt attempt = QuizAttempt.builder()
                .user(user)
                .quiz(quiz)
                .score(score)
                .totalMarks(totalMarks)
                .timeTakenSeconds(timeTaken)
                .correctAnswers(correct)
                .totalQuestions(questions.size())
                .completed(true)
                .build();

        return attemptRepository.save(attempt);
    }

    public List<QuizAttempt> getLeaderboardForQuiz(Long quizId) {
        return attemptRepository
                .findByQuizIdAndCompletedTrueOrderByScoreDescTimeTakenSecondsAsc(quizId);
    }

    public List<QuizAttempt> getGlobalLeaderboard() {
        return attemptRepository.findGlobalLeaderboard();
    }

    public List<QuizAttempt> getUserHistory(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return attemptRepository.findByUserIdOrderByAttemptedAtDesc(user.getId());
    }

    public Map<String, Object> getUserStats(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalAttempts", attemptRepository.countCompletedByUser(user.getId()));
        Double avg = attemptRepository.avgScoreByUser(user.getId());
        stats.put("avgScore", avg != null ? Math.round(avg * 10.0) / 10.0 : 0);
        return stats;
    }

    // Admin methods
    public Quiz saveQuiz(Quiz quiz) {
        return quizRepository.save(quiz);
    }

    public Question saveQuestion(Question question) {
        return questionRepository.save(question);
    }

    public void deleteQuiz(Long id) {
        quizRepository.deleteById(id);
    }

    public List<Quiz> getAllQuizzes() {
        return quizRepository.findAll();
    }
}
