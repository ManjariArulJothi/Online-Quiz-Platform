package com.manjari.quiz.config;

import com.manjari.quiz.model.*;
import com.manjari.quiz.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        seedUsers();
        seedJavaQuiz();
        seedDsaQuiz();
        seedGeneralQuiz();
    }

    private void seedUsers() {
        if (!userRepository.existsByUsername("admin")) {
            userRepository.save(User.builder()
                    .username("admin").email("admin@quiz.com")
                    .password(passwordEncoder.encode("admin123"))
                    .role("ROLE_ADMIN").build());
        }
        if (!userRepository.existsByUsername("manjari")) {
            userRepository.save(User.builder()
                    .username("manjari").email("manjaripa20@gmail.com")
                    .password(passwordEncoder.encode("manjari123"))
                    .role("ROLE_USER").build());
        }
        if (!userRepository.existsByUsername("testuser")) {
            userRepository.save(User.builder()
                    .username("testuser").email("test@quiz.com")
                    .password(passwordEncoder.encode("test123"))
                    .role("ROLE_USER").build());
        }
    }

    private void seedJavaQuiz() {
        Quiz quiz = quizRepository.save(Quiz.builder()
                .title("Java Fundamentals").category("Java")
                .description("Test your core Java knowledge — OOP, collections, and more.")
                .timeLimitSeconds(300).active(true).build());

        String[][] qna = {
            {"MCQ", "Which keyword is used to inherit a class in Java?", "extends|implements|inherits|super", "extends"},
            {"MCQ", "What is the default value of an int in Java?", "0|1|null|-1", "0"},
            {"TRUE_FALSE", "Java is a platform-independent language.", "True|False", "True"},
            {"MCQ", "Which collection allows duplicate elements?", "Set|Map|List|HashSet", "List"},
            {"MCQ", "What does JVM stand for?", "Java Virtual Machine|Java Variable Model|Java Verified Module|Java Value Manager", "Java Virtual Machine"},
            {"TRUE_FALSE", "The String class in Java is mutable.", "True|False", "False"},
            {"MCQ", "Which access modifier makes a member accessible everywhere?", "private|protected|public|default", "public"},
            {"MCQ", "What is the output of 5 / 2 in Java (integer division)?", "2.5|2|3|2.0", "2"},
            {"TRUE_FALSE", "Java supports multiple inheritance through classes.", "True|False", "False"},
            {"MCQ", "Which exception is thrown when dividing by zero?", "NullPointerException|ArithmeticException|NumberFormatException|StackOverflowError", "ArithmeticException"},
        };
        saveQuestions(quiz, qna);
    }

    private void seedDsaQuiz() {
        Quiz quiz = quizRepository.save(Quiz.builder()
                .title("Data Structures & Algorithms").category("DSA")
                .description("Arrays, linked lists, trees, sorting — core DSA concepts.")
                .timeLimitSeconds(360).active(true).build());

        String[][] qna = {
            {"MCQ", "What is the time complexity of binary search?", "O(n)|O(log n)|O(n log n)|O(1)", "O(log n)"},
            {"MCQ", "Which data structure uses LIFO order?", "Queue|Stack|LinkedList|Tree", "Stack"},
            {"TRUE_FALSE", "Arrays have O(1) access time by index.", "True|False", "True"},
            {"MCQ", "What is the worst-case time complexity of QuickSort?", "O(n log n)|O(n)|O(n²)|O(log n)", "O(n²)"},
            {"MCQ", "Which traversal visits root first in a binary tree?", "Inorder|Postorder|Preorder|Level-order", "Preorder"},
            {"TRUE_FALSE", "A linked list allows O(1) random access.", "True|False", "False"},
            {"MCQ", "What is the space complexity of merge sort?", "O(1)|O(log n)|O(n)|O(n²)", "O(n)"},
            {"MCQ", "Which data structure is used for BFS?", "Stack|Queue|Heap|Graph", "Queue"},
            {"TRUE_FALSE", "A binary search tree must be balanced to function correctly.", "True|False", "False"},
            {"MCQ", "Which sorting algorithm is stable and has O(n log n) average case?", "QuickSort|BubbleSort|MergeSort|SelectionSort", "MergeSort"},
        };
        saveQuestions(quiz, qna);
    }

    private void seedGeneralQuiz() {
        Quiz quiz = quizRepository.save(Quiz.builder()
                .title("General Knowledge").category("General")
                .description("Fun general knowledge quiz — science, tech, and world facts.")
                .timeLimitSeconds(240).active(true).build());

        String[][] qna = {
            {"MCQ", "What does CPU stand for?", "Central Processing Unit|Computer Power Unit|Central Program Utility|Core Processing Unit", "Central Processing Unit"},
            {"MCQ", "Which planet is known as the Red Planet?", "Venus|Jupiter|Mars|Saturn", "Mars"},
            {"TRUE_FALSE", "HTML is a programming language.", "True|False", "False"},
            {"MCQ", "Who invented the World Wide Web?", "Bill Gates|Tim Berners-Lee|Linus Torvalds|Steve Jobs", "Tim Berners-Lee"},
            {"MCQ", "What does HTTP stand for?", "HyperText Transfer Protocol|High Transfer Text Protocol|HyperText Transmission Process|Host Transfer Text Protocol", "HyperText Transfer Protocol"},
            {"TRUE_FALSE", "Python is a statically typed language.", "True|False", "False"},
            {"MCQ", "What is the binary representation of the decimal number 10?", "1010|1100|1001|0110", "1010"},
            {"MCQ", "Which company developed the Android operating system?", "Apple|Microsoft|Google|Samsung", "Google"},
        };
        saveQuestions(quiz, qna);
    }

    private void saveQuestions(Quiz quiz, String[][] qna) {
        for (int i = 0; i < qna.length; i++) {
            questionRepository.save(Question.builder()
                    .quiz(quiz)
                    .questionType(Question.QuestionType.valueOf(qna[i][0]))
                    .questionText(qna[i][1])
                    .options(qna[i][2])
                    .correctAnswer(qna[i][3])
                    .marks(1)
                    .orderIndex(i)
                    .build());
        }
    }
}
