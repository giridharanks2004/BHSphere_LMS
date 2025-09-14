package com.bhsphere.lmsportal.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bhsphere.lmsportal.Model.Quiz;

@Repository
public interface QuizRepository extends JpaRepository<Quiz,Long>{
    
}
