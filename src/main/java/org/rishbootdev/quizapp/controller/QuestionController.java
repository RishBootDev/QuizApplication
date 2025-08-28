package org.rishbootdev.quizapp.controller;


import org.rishbootdev.quizapp.model.Question;
import org.rishbootdev.quizapp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/questions")
@CrossOrigin
public class QuestionController {

    @Autowired
    private QuizService serv;

    @GetMapping("/all")
    public List<Question> getAllQuestions(){
        return serv.getAllQuestions();
    }

    @GetMapping("/category/{category}")
    public List<Question> getByCategory(@PathVariable  String category){
        return serv.getByCategory(category);
    }

    @PostMapping("/add")
    public Question addQuestion(@RequestBody Question question){
        return serv.addQuestion(question);
    }

}
