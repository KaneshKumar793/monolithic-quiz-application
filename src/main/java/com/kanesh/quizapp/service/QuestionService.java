package com.kanesh.quizapp.service;

import com.kanesh.quizapp.dao.QuestionDao;
import com.kanesh.quizapp.model.Questionsi;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionDao questionDao;

    public ResponseEntity<List<Questionsi>>  getAllQuestion() {

        try {
            return new ResponseEntity<>(questionDao.findAll(), HttpStatus.OK);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);

    }


    public ResponseEntity<List<Questionsi>>  getQuestionBycategory(String category) {

     try {
         return new ResponseEntity<>(questionDao.findByCategoryIgnoreCase(category), HttpStatus.FOUND);
     } catch (Exception e) {
         e.printStackTrace();
     }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.NOT_FOUND);

    }

    public ResponseEntity<String> addQuestion(Questionsi questionsi) {

        questionDao.save(questionsi);
        return new ResponseEntity<>("success", HttpStatus.CREATED);


    }

    public ResponseEntity<String>  deleQuestion(int id) {

        questionDao.deleteById(id);
        return new ResponseEntity<>("success" , HttpStatus.GONE);
    }

    public ResponseEntity<Questionsi>  updated(int id, Questionsi questionsi) {


        Questionsi existingQuestion = questionDao.findById(id).orElse(null);
        existingQuestion.setQuestionTitlle(questionsi.getQuestionTitlle());
        existingQuestion.setOption1(questionsi.getOption1());
        existingQuestion.setOption2(questionsi.getOption2());
        existingQuestion.setOption3(questionsi.getOption3());
        existingQuestion.setOption4(questionsi.getOption4());
        existingQuestion.setRightAnswer(questionsi.getRightAnswer());
        existingQuestion.setDifficultyLevel(questionsi.getDifficultyLevel());
        existingQuestion.setCategory(questionsi.getCategory());

        return new ResponseEntity<>(questionDao.save(existingQuestion), HttpStatus.OK);


    }
}
