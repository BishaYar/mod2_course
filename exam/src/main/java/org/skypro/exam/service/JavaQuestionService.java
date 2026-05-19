package org.skypro.exam.service;

import org.skypro.exam.model.Question;
import org.skypro.exam.interfaces.QuestionService;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class JavaQuestionService implements QuestionService {
    private final Set<Question> questions;

    public JavaQuestionService() {

        questions = new HashSet<>();

        questions.add(new Question("Что такое объект? ", "Это экземпляр класса"));
        questions.add(new Question("Что такое метод? ", "Блок кода"));
        questions.add(new Question("Что такое конструктор? ", "Это спец.метод класса"));
        questions.add(new Question("Что такое наследование? ", "Это способ создания нового класса"));
        questions.add(new Question("Что такое интерфейс? ", "Это особый класс, опред. поведение"));
        questions.add(new Question("Что такое фреймворк? ", "Это набор классов, компонентов"));
        questions.add(new Question("Что такое класс? ", "Это шаблон объектов"));
        questions.add(new Question("Java типизированный язык? ", "Да"));

    }

    public void clear() {
        questions.clear();
    }

    @Override
    public Question add(String quest, String ans) {
        Question question1 = new Question(quest, ans);
        questions.add(question1);
        return question1;
    }

    @Override
    public Question add(Question question) {
        questions.add(question);
        return question;
    }

    @Override
    public Question remove(Question question) {
        Question question1 = new Question(question.getQuestion(), question.getAnswer());
        if (!questions.isEmpty() && question.equals(question1)) {
            questions.remove(question1);
        }
        return question;
    }

    @Override
    public Collection<Question> getAll() {
        return questions.stream().toList();
    }

    @Override
    public Question getRandomQuestion() {
        if (questions.isEmpty()) {
            throw new IllegalStateException("Список вопросов пуст");
        }

        Random randomQuest = new Random();
        int size = questions.size();
        int index = randomQuest.nextInt(size);

        return questions.stream()
                .skip(index)
                .findFirst()
                .orElse(null);
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        Collection<Question> collectionQuestion = new HashSet<>();

        for (int i = 1; i <= amount; i++) {
              collectionQuestion.add(getRandomQuestion());
        }

        return collectionQuestion;
    }

    @Override
    public int size() {
        return questions.size();
    }

}
