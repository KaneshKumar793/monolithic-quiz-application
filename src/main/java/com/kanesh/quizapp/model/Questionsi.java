package com.kanesh.quizapp.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
//@NoArgsConstructor
//@AllArgsConstructor

@JsonPropertyOrder({
        "id",
        "questionTitlle",
        "option1",
        "option2",
        "option3",
        "option4",
        "rightAnswer",
        "difficultyLevel",
        "category"
})

@Data
public class Questionsi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String questionTitlle;
    private String option1;
    private String option2;
    private String option3;
    private String option4;
    private String rightAnswer;
    private String difficultyLevel;
    private String category;
}
