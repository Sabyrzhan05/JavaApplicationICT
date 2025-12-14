package ictjava.repository;

import ictjava.model.QuizQuestion;
import java.util.List;

public interface QuizQuestionRepository {

    void save(QuizQuestion question);

    QuizQuestion findById(int id);

    List<QuizQuestion> findAll();

    void update(QuizQuestion question);

    void deleteById(int id);
}

