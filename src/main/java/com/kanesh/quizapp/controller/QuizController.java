package com.kanesh.quizapp.controller;

import com.kanesh.quizapp.model.QuestionWrapper;
import com.kanesh.quizapp.model.Questionsi;
import com.kanesh.quizapp.model.Response;
import com.kanesh.quizapp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    QuizService quizService;

    @PostMapping("create")
    public ResponseEntity <String> createQuiz(@RequestParam String category,@RequestParam int numQ,@RequestParam String title  ){

        return quizService.createQuiz(category, numQ,title);
    }

    @GetMapping("qet/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuiz(@PathVariable Integer id){

       return quizService.getquiz(id);
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer>  submitQuiz(@PathVariable Integer id, @RequestBody List<Response> responses){
        return quizService.calculateResult(id, responses);
    }
}
