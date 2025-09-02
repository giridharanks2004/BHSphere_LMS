package com.bhsphere.lmsportal.Contoller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bhsphere.lmsportal.Model.Course;
import com.bhsphere.lmsportal.Service.CourseService;

@RestController
@RequestMapping("/api/learnsphere/courses")
public class CourseController {

    @Autowired
    CourseService cService;

    //create a course
    @PostMapping("/create")
    public ResponseEntity<Course> createCourse(@RequestBody Course course){
        return new ResponseEntity<>(cService.createCourse(course),HttpStatus.CREATED);
    }

    //get all courses
    @GetMapping("/all")
    public ResponseEntity<List<Course>> allcourses(){
        return new ResponseEntity<List<Course>>(cService.allcourses(),HttpStatus.OK);
    }

    //get by course id
    @GetMapping("/by")
    public ResponseEntity<?> getByid(@RequestParam("courseID") Long id){
        ResponseEntity<Course> res = new ResponseEntity<Course>(cService.getByid(id),HttpStatus.OK);
        if(!res.hasBody()){
            return new ResponseEntity<>("course not found",HttpStatus.NOT_FOUND);
        }
        return res;
    }

    //search by id
    @GetMapping("/search")
    public ResponseEntity<List<Course>> getByKeyWord(@RequestParam("title") String title){
        return new ResponseEntity<>(cService.getbyKeywords(title),HttpStatus.FOUND);
    }
    //update course
    @PutMapping("/update")
    public ResponseEntity<?> updatecourse(@RequestBody Course course){
        Course newCourse = cService.updateCourse(course);
        if(newCourse == null){
            return new ResponseEntity<>("course you are trying to update is not found",HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(newCourse,HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteCourse(@RequestParam("DeleteID") Long id){
        try {
            cService.delete(id);
            return new ResponseEntity<>("deletion done",HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("deletion failed",HttpStatus.NOT_FOUND);
        }
    }

    
}
