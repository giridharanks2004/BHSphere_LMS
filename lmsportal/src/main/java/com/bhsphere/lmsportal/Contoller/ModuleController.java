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

import com.bhsphere.lmsportal.Model.Course;
import com.bhsphere.lmsportal.Model.Module;
import com.bhsphere.lmsportal.Service.CourseService;
import com.bhsphere.lmsportal.Service.ModuleService;
@RestController
@RequestMapping("api/lms/courses/module")
public class ModuleController {
    @Autowired
    CourseService cService;

    @Autowired
    ModuleService moduleService;
    @PostMapping("/admin/create")
    public ResponseEntity<?> createModule(@RequestBody Module module){
        if(module.getCourse().getId() == null){
            return new ResponseEntity<>("course id is null",HttpStatus.NOT_FOUND);
        }
        Course course = cService.getByid(module.getCourse().getId());
        module.setCourse(course);
        return new ResponseEntity<>(moduleService.createModule(module),HttpStatus.ACCEPTED);
        
    }
    @GetMapping
    public ResponseEntity<?> getmodulesbycourse(@RequestParam("courseID") Long courseid){
        if(cService.getByid(courseid)!=null){
            return new ResponseEntity<>(moduleService.getModulesInCourse(courseid),HttpStatus.OK);
        }
        return new ResponseEntity<>("not found",HttpStatus.NOT_FOUND);
    }

    @PutMapping("/admin/update")
    public ResponseEntity<?> updateModule(@RequestBody Module module){
        if(cService.getByid(module.getCourse().getId()) == null){
            return new ResponseEntity<>("course id is null",HttpStatus.NOT_FOUND);
        }
        if(moduleService.getbyid(module.getId())==null){
            return new ResponseEntity<>("module is is null",HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(moduleService.createModule(module),HttpStatus.OK);
    }

    @PutMapping("/admin/add-quiz")
    public ResponseEntity<?> addQuizToModule(@RequestParam Long modid, @RequestParam Long quizid){
        ResponseEntity<Module> res = new ResponseEntity<>(moduleService.addQuizToMod(modid, quizid),HttpStatus.OK);
        if(res.hasBody()){
            return res;
        }

        return new ResponseEntity<>("quiz or module not found",HttpStatus.NOT_FOUND);
    }
}