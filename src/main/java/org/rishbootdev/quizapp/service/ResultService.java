package org.rishbootdev.quizapp.service;

import org.rishbootdev.quizapp.model.Answer;
import org.rishbootdev.quizapp.model.Question;
import org.rishbootdev.quizapp.model.Root;
import org.rishbootdev.quizapp.repository.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ResultService {

    @Autowired
    private QuestionRepo repo;

    public Root result(Root root){
        for(Answer answer : root.getAnswers()){
            Question question = repo.findById(answer.getQuestionId()).orElse(null);
           // System.out.println(answer.getSelectedOption().equals(question.getRightAnswer()));
            if (question != null && answer.getSelectedOption() != null &&
                    answer.getSelectedOption().equalsIgnoreCase(question.getRightAnswer())) {
                answer.setCorrect(true);
            }
        }

        System.out.println(root);
        return root;
    }

}
