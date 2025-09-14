package com.bhsphere.lmsportal.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bhsphere.lmsportal.Model.Question;
import com.bhsphere.lmsportal.Model.Quiz;
import com.bhsphere.lmsportal.Repository.QuizRepository;

@Service
public class QuizService {
    @Autowired
    QuizRepository quizDB;

    public Quiz createQuiz(Quiz q){
        return quizDB.save(q);
    }

    public Quiz getQuizById(Long Id){
        return quizDB.findById(Id).orElse(null);
    }

    public List<Quiz> getallQuiz(){
        return quizDB.findAll();
    }

    public Quiz addQuestions(Long Quizid,Question question){
        Quiz quiz = getQuizById(Quizid);
        if(quiz == null){
            return null;
        }
        quiz.addtolist(question);
        return quizDB.save(quiz);
    }
}
