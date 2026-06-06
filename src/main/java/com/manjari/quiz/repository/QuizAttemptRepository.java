package com.manjari.quiz.repository;

import com.manjari.quiz.model.QuizAttempt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface QuizAttemptRepository extends JpaRepository<QuizAttempt, Long> {

    List<QuizAttempt> findByUserIdOrderByAttemptedAtDesc(Long userId);

    List<QuizAttempt> findByQuizIdAndCompletedTrueOrderByScoreDescTimeTakenSecondsAsc(Long quizId);

    Optional<QuizAttempt> findTopByUserIdAndQuizIdOrderByScoreDesc(Long userId, Long quizId);

    @Query("SELECT qa FROM QuizAttempt qa WHERE qa.completed = true ORDER BY qa.score DESC, qa.timeTakenSeconds ASC")
    List<QuizAttempt> findGlobalLeaderboard();

    @Query("SELECT COUNT(qa) FROM QuizAttempt qa WHERE qa.user.id = :userId AND qa.completed = true")
    int countCompletedByUser(@Param("userId") Long userId);

    @Query("SELECT AVG(qa.score) FROM QuizAttempt qa WHERE qa.user.id = :userId AND qa.completed = true")
    Double avgScoreByUser(@Param("userId") Long userId);

    boolean existsByUserIdAndQuizId(Long userId, Long quizId);
}
