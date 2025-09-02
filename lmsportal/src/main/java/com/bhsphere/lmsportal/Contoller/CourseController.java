package com.bhsphere.lmsportal.Contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bhsphere.lmsportal.Model.Course;
import com.bhsphere.lmsportal.Service.CourseService;

@RestController
@RequestMapping("/api/learnsphere/courses")
public class CourseController {

    @Autowired
    CourseService cService;

    //create a course
    public ResponseEntity<Course> createCourse(@RequestBody Course course){
        return new ResponseEntity<>(cService.createCourse(course),HttpStatus.CREATED);
    }

    
    
}
