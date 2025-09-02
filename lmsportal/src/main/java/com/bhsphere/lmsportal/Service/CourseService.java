package com.bhsphere.lmsportal.Service;

import java.util.List;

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

    public List<Course> allcourses(){
        return courseDB.findAll();
    }

    public Course getByid(Long id){
        return courseDB.findById(id).orElse(null);
    }

    public List<Course> getbyKeywords(String keyword){
        return courseDB.findByTitleContainingIgnoreCase(keyword);
    }
    public Course updateCourse(Course course){
        if(getByid(course.id)==null){
            return null;
        }
        return courseDB.save(course);
    }
    public void delete(Long id) throws Exception{
        courseDB.delete(getByid(id));
    }
}
