package org.rishbootdev.quizapp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Data
@Getter
@Setter
@NoArgsConstructor
public class Quiz {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer id;
    private String title;
    private int numQ;
    private String category;

    @ManyToMany(cascade =CascadeType.ALL)
    @JoinTable(name = "quiz_question",
              joinColumns = @JoinColumn(name = "id"),
               inverseJoinColumns = @JoinColumn(name="qid"))
    private List<Question>  questionList;

    public Quiz(String title,String category) {
        this.title = title;
        this.category=category;
    }

    public Question addQuestion(Question question){
        this.questionList.add(question);
        return question;
    }
}
