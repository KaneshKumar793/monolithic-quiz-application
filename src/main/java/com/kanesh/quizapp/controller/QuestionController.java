package com.kanesh.quizapp.controller;

import com.kanesh.quizapp.model.Questionsi;
import com.kanesh.quizapp.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @GetMapping("allQuestions")
    public ResponseEntity<List<Questionsi>>  getAllQuestion(){

        return (questionService.getAllQuestion());


    }


    @GetMapping("category/{category}")
    public ResponseEntity<List<Questionsi>>  getQuestionBycategory(@PathVariable String category){

        return questionService.getQuestionBycategory(category);



    }

    @PostMapping("/add")
    public ResponseEntity<String>   addQuestion(@RequestBody Questionsi questionsi){

        return questionService.addQuestion(questionsi);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<String>  deleQuestion(@PathVariable int id){

        return questionService.deleQuestion(id);
    }

    @PutMapping("update/{id}")
    public ResponseEntity<Questionsi> updatebyid( @PathVariable int id,@RequestBody Questionsi questionsi){

        return questionService.updated(id, questionsi);

    }


}
