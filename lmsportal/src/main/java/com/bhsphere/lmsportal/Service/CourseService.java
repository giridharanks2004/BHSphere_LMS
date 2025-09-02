package com.bhsphere.lmsportal.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bhsphere.lmsportal.Model.Course;
import com.bhsphere.lmsportal.Repository.CourseRepository;

@Service
public class CourseService {
    
    @Autowired
    CourseRepository courseDB;

    public Course createCourse(Course course){
        return courseDB.save(course);
    }
}
