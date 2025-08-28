package org.rishbootdev.quizapp.controller;


import org.rishbootdev.quizapp.model.Question;
import org.rishbootdev.quizapp.model.Quiz;
import org.rishbootdev.quizapp.repository.QuestionRepo;
import org.rishbootdev.quizapp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
@CrossOrigin
public class QuizController {

    @Autowired
    private QuizService serv;

    @PostMapping("/create")
    public ResponseEntity<Quiz> createQuiz(@RequestParam String category,@RequestParam String title){
        Quiz quiz=new Quiz(title,category);
        return ResponseEntity.ok(serv.createQuiz(quiz));

    }
    @PostMapping("/adddQuestion/{questionId}/{id}")
    public Question addQuestion(@PathVariable int questionId,@PathVariable int id){
        return serv.addQuestion(id,questionId);
    }
    @GetMapping("/all")
    public List<Quiz> getAllQuizzes() {
        return serv.getAllQuizzes();
    }

    @GetMapping("/{id}")
    public Quiz getQuizById(@PathVariable int id) {
        return serv.getQuizById(id);
    }



}
