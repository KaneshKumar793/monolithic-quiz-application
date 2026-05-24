package com.kanesh.quizapp.dao;

import com.kanesh.quizapp.model.Questionsi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionDao extends JpaRepository<Questionsi, Integer> {

    List<Questionsi> findByCategoryIgnoreCase(String category);


    @Query(value = "SELECT * FROM questionsi q WHERE q.category = :category ORDER BY RANDOM() LIMIT :numQ",
            nativeQuery = true)
    List<Questionsi> finfRandomQuestionsByCategory(String category, int numQ);
}
