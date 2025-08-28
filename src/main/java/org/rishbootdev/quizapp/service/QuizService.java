package org.rishbootdev.quizapp.service;


import jakarta.transaction.Transactional;
import org.rishbootdev.quizapp.model.Question;
import org.rishbootdev.quizapp.model.Quiz;
import org.rishbootdev.quizapp.repository.QuestionRepo;
import org.rishbootdev.quizapp.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class QuizService {

    @Autowired
    private QuizRepository repo;
    @Autowired
    private QuestionRepo qrepo;

    public Quiz createQuiz(Quiz quiz){
        return repo.save(quiz);
    }

    @Transactional
    public Question addQuestion(int id, int questionId){
        Quiz quiz=repo.findById(id).orElse(null);
        Question question=qrepo.findById(questionId).orElse(null);
        List<Question> list=quiz.getQuestionList();
        list.add(question);
        quiz.setNumQ(list.size());

        repo.save(quiz);
        return question;
    }
    @Transactional
    public void removeQuestionFromQuiz(int id,int quizId){
        Quiz quiz=repo.findById(quizId).orElse(null);
        Question question =qrepo.findById(id).orElse(null);

        quiz.getQuestionList().remove(question);

        repo.save(quiz);
    }

    public List<Question> getAllQuestions(){
        return qrepo.findAll();
    }

    public List<Question> getByCategory(String category) {
        return qrepo.getByCategory(category);
    }

    public Question addQuestion(Question question) {
        return qrepo.save(question);
    }

    public List<Quiz> getAllQuizzes() {
        return repo.findAll();
    }

    public Quiz getQuizById(int id) {
        return repo.findById(id).orElse(null);
    }
}
