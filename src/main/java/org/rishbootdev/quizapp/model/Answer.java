package org.rishbootdev.quizapp.model;

import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
public class Answer {
    private int questionId;
    private String selectedOption;
    private boolean isCorrect;
}
