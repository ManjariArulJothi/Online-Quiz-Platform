package com.manjari.quiz.controller;

import com.manjari.quiz.model.*;
import com.manjari.quiz.service.QuizService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
@RequiredArgsConstructor
public class QuizController {

    private final QuizService quizService;

    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        List<Quiz> quizzes = quizService.getAllActiveQuizzes();
        Map<String, Object> stats = quizService.getUserStats(userDetails.getUsername());
        model.addAttribute("quizzes", quizzes);
        model.addAttribute("stats", stats);
        model.addAttribute("username", userDetails.getUsername());
        return "quiz/dashboard";
    }

    @GetMapping("/quiz/{id}/start")
    public String startQuiz(@PathVariable Long id,
                            @AuthenticationPrincipal UserDetails userDetails,
                            Model model) {
        Quiz quiz = quizService.getQuizById(id);
        List<Question> questions = quizService.getQuestionsByQuiz(id);
        model.addAttribute("quiz", quiz);
        model.addAttribute("questions", questions);
        model.addAttribute("username", userDetails.getUsername());
        return "quiz/take-quiz";
    }

    @PostMapping("/quiz/{id}/submit")
    public String submitQuiz(@PathVariable Long id,
                             @AuthenticationPrincipal UserDetails userDetails,
                             @RequestParam Map<String, String> allParams,
                             @RequestParam(defaultValue = "0") int timeTaken,
                             Model model) {
        Map<String, String> answers = new HashMap<>();
        allParams.forEach((k, v) -> {
            if (k.startsWith("q_")) answers.put(k, v);
        });

        QuizAttempt attempt = quizService.submitQuiz(id, userDetails.getUsername(), answers, timeTaken);
        model.addAttribute("attempt", attempt);
        model.addAttribute("quiz", attempt.getQuiz());
        return "quiz/result";
    }

    @GetMapping("/quiz/{id}/leaderboard")
    public String quizLeaderboard(@PathVariable Long id, Model model) {
        Quiz quiz = quizService.getQuizById(id);
        List<QuizAttempt> leaderboard = quizService.getLeaderboardForQuiz(id);
        model.addAttribute("quiz", quiz);
        model.addAttribute("leaderboard", leaderboard);
        return "leaderboard/quiz-leaderboard";
    }

    @GetMapping("/leaderboard")
    public String globalLeaderboard(Model model) {
        List<QuizAttempt> leaderboard = quizService.getGlobalLeaderboard();
        model.addAttribute("leaderboard", leaderboard);
        return "leaderboard/global-leaderboard";
    }

    @GetMapping("/my-history")
    public String myHistory(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        List<QuizAttempt> history = quizService.getUserHistory(userDetails.getUsername());
        Map<String, Object> stats = quizService.getUserStats(userDetails.getUsername());
        model.addAttribute("history", history);
        model.addAttribute("stats", stats);
        model.addAttribute("username", userDetails.getUsername());
        return "quiz/history";
    }
}
