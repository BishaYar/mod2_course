package org.skypro.exam.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.exam.interfaces.QuestionService;
import org.skypro.exam.model.Question;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ExaminerServiceImplTest {

    @Mock
    private QuestionService questionService;

    @InjectMocks
    private ExaminerServiceImpl examinerService;

    @Test
    void getQuestionsTest() {
        Question q1 = new Question("Q1", "A1");
        Question q2 = new Question("Q2", "A2");
        Collection<Question> questions = List.of(q1, q2);

        questionService.add(q1);
        questionService.add(q2);

        Collection<Question> result = examinerService.getQuestions(2);

        assertEquals(2, result.size());
        verify(questionService, times(1)).getQuestions(2);

    }


    @Test
    void getQuestionsBadRequestTest() {
        when(questionService.size()).thenReturn(2);

        Assertions.assertThrows(ResponseStatusException.class, () -> {
            examinerService.getQuestions(5);
        });

        verify(questionService, never()).getRandomQuestion();
    }
}