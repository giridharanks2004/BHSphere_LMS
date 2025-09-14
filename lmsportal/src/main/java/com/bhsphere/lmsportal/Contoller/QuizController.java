package com.bhsphere.lmsportal.Contoller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bhsphere.lmsportal.Model.Question;
import com.bhsphere.lmsportal.Model.Quiz;
import com.bhsphere.lmsportal.Service.QuizService;

@RestController
@RequestMapping("api/lms/courses/module")
public class QuizController {
    @Autowired
    QuizService qService;

    @GetMapping("/allQuizes")
    public ResponseEntity<List<Quiz>> allQuiz(){
        return new ResponseEntity<>(qService.getallQuiz(),HttpStatus.OK);
    }

    @PostMapping("/quizcreate")
    public ResponseEntity<?> createQuiz(@RequestBody Quiz quiz){
        return new ResponseEntity<>(qService.createQuiz(quiz),HttpStatus.OK);
    }

    @GetMapping("/Quiz")
    public ResponseEntity<?> getbyId(@RequestParam("id") Long id){
        ResponseEntity<Quiz> res = new ResponseEntity<>(qService.getQuizById(id),HttpStatus.OK);

        if(res.getBody() == null){
            return new ResponseEntity<>("not found",HttpStatus.NOT_FOUND);
        }

        return res;
    }

    @PutMapping("/addQuestion")
    public ResponseEntity<?> addQuestion(@RequestParam("id") Long id, @RequestBody Question question){
         ResponseEntity<Quiz> res = new ResponseEntity<>(qService.addQuestions(id, question),HttpStatus.OK);

         if(res.hasBody()){
            return res;   
         }
         return new ResponseEntity<>(HttpStatus.NOT_FOUND);
         
    }
    
}
