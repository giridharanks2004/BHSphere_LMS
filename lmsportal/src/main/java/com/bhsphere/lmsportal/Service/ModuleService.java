package com.bhsphere.lmsportal.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bhsphere.lmsportal.Model.Module;
import com.bhsphere.lmsportal.Model.Quiz;
import com.bhsphere.lmsportal.Repository.ModuleRepository;

@Service
public class ModuleService{
    
    @Autowired
    ModuleRepository modDB;

    @Autowired
    QuizService quizService;
    public Module createModule(Module mod){
        return modDB.save(mod);
    }

    public List<Module> getModulesInCourse(Long courseid){
        return modDB.findByCourseId(courseid);
    }

    public Module getbyid(Long id){
        return modDB.findById(id).orElse(null);
    }

    public Module addQuizToMod(Long ModID, Long QuizID){
        Module mod = getbyid(ModID);
        Quiz quiz = quizService.getQuizById(QuizID);
        if(mod == null){
            return null;
        }
        if(quiz == null){
            return null;
        }
        mod.addQuiz(quiz);
        return modDB.save(mod);
    }
}
