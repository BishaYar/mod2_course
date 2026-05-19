package org.skypro.exam.controller;

import org.skypro.exam.model.Question;
import org.skypro.exam.service.JavaQuestionService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/exam/java")
public class JavaQuestionController {

    private final JavaQuestionService javaQuestionService;

    public JavaQuestionController(JavaQuestionService javaQuestionService) {
        this.javaQuestionService = javaQuestionService;
    }

    @PostMapping("/add")
    public void addQuestion (@RequestParam String question, @RequestParam String answer) {
        javaQuestionService.add(question, answer);
    }

    @DeleteMapping("/remove")
    public void deleteQuestion (Question question) {
        javaQuestionService.remove(question);
    }

    @GetMapping
    public Collection<Question> getAll() {
        return javaQuestionService.getAll();
    }

    @GetMapping("/{amount}")
    public Collection<Question> getQuestions(@PathVariable("amount") int amount) {
         return javaQuestionService.getQuestions(amount);
    }
}
