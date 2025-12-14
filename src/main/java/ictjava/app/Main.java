package ictjava.app;

import ictjava.model.QuizQuestion;
import ictjava.repository.QuizQuestionRepository;
import ictjava.repository.postgres.PostgresQuizQuestionRepository;
import ictjava.repository.mongo.MongoQuizQuestionRepository;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        QuizQuestionRepository repository = new PostgresQuizQuestionRepository();
        //QuizQuestionRepository repository = new MongoQuizQuestionRepository(); //for Mongo

        QuizQuestion question1 = new QuizQuestion(
                1,
                "What is the main function of the CPU?",
                "Store data permanently",
                "Execute instructions",
                "Control power supply",
                "Manage network traffic",
                "B"
        );

        QuizQuestion question2 = new QuizQuestion(
                2,
                "Which type of memory is volatile?",
                "ROM",
                "SSD",
                "RAM",
                "HDD",
                "C"
        );

        QuizQuestion question3 = new QuizQuestion(
                3,
                "What does ALU stand for?",
                "Arithmetic Logic Unit",
                "Advanced Link Utility",
                "Active Logic User",
                "Analog Logic Unit",
                "A"
        );

        List<QuizQuestion> questions = List.of(question1, question2, question3);
        questions.forEach(repository::save);

        System.out.println("All questions from the database:");
        repository.findAll().forEach(q ->
                System.out.println(q.getId() + " | " + q.getQuestionText() + " | Correct: " + q.getCorrectAnswer())
        );

        QuizQuestion found = repository.findById(1);
        System.out.println("Found by ID 1: " + found.getQuestionText());

        question1.setQuestionText("What is the main f f ?");
        repository.update(question1);
        System.out.println("Question updated");

        repository.deleteById(3);
        System.out.println("Question deleted (ID 3)");
    }
}
