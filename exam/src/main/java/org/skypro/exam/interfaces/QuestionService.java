package org.skypro.exam.interfaces;

import org.skypro.exam.model.Question;

import java.util.Collection;

public interface QuestionService {

    Question add(String quest, String ans);

    Question add(Question question);

    Question remove(Question question);

    Collection<Question> getAll();

    Question getRandomQuestion();

    Collection<Question> getQuestions(int amount);

    int size();
}
