package com.bhsphere.lmsportal.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bhsphere.lmsportal.Model.Question;

@Repository
public interface QuestionRepository extends JpaRepository<Question,Long> {
    
}
