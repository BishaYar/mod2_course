package org.skypro.exam.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.skypro.exam.model.Question;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

public class JavaQuestionServiceTest {
    @Autowired
    private JavaQuestionService service;

    @BeforeEach
    void setUp() {
        service = new JavaQuestionService();
        service.clear();
        service.add(new Question("Q1", "A1"));
        service.add(new Question("Q2", "A2"));
    }

    @Test
    void addParamStringTest() {
        service.add("Q3", "A3");
        Assertions.assertEquals(3, service.getAll().size());
    }

    @Test
    void addTest() {
        service.add(new Question("Q3", "A3"));
        Assertions.assertEquals(3, service.getAll().size());
    }

    @Test
    void getAllTest() {
        setUp();
        Assertions.assertEquals(2, service.getAll().size());
        Collection<Question> all = service.getAll();
        Assertions.assertEquals(2, all.size());
    }

    @Test
    void removeQuestionTest() {
        service.remove(new Question("Q1", "A1"));
        assertEquals(1, service.getAll().size());
        assertFalse(service.getAll().contains(new Question("Q1", "A1")));
    }

    @Test
    void getQuestionsTest() {
        Question q = service.getRandomQuestion();
        assertNotNull(q);
        assertTrue(q.getQuestion().matches("Q[12]"));
    }
}
