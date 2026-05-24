package com.kanesh.quizapp.service;

import com.kanesh.quizapp.dao.QuestionDao;
import com.kanesh.quizapp.dao.QuizDao;
import com.kanesh.quizapp.model.QuestionWrapper;
import com.kanesh.quizapp.model.Questionsi;
import com.kanesh.quizapp.model.Quiz;
import com.kanesh.quizapp.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    QuizDao quizDao;

    @Autowired
    QuestionDao questionDao;

    public  ResponseEntity<String> createQuiz(String category, int numQ, String title) {

        List<Questionsi> questionsis = questionDao.finfRandomQuestionsByCategory( category, numQ);

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionsis(questionsis);
        quizDao.save(quiz);

        return new ResponseEntity<>("Success :" , HttpStatus.CREATED);

    }

    public ResponseEntity<List<QuestionWrapper>> getquiz(Integer id) {
       Optional <Quiz> quiz = quizDao.findById(id);
       List<Questionsi> questionFromDB = quiz.get().getQuestionsis();

       List<QuestionWrapper> questionForUser = new ArrayList<>();

       for (Questionsi q : questionFromDB){

           QuestionWrapper qw = new QuestionWrapper(q.getId(), q.getQuestionTitlle(), q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4());
           questionForUser.add(qw );

       }
       return new ResponseEntity<>(questionForUser, HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
        Optional<Quiz> quiz = quizDao.findById(id);
        List<Questionsi> questionsis = quiz.get().getQuestionsis();
        int right = 0;
        int i = 0;
        for(Response response : responses){
            if(response.getResponse().equals(questionsis.get(i).getRightAnswer()))
                right++;

            i++;
        }
        return new ResponseEntity<>(right, HttpStatus.OK);
    }
}
