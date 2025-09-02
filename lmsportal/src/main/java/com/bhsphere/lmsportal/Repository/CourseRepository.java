package com.bhsphere.lmsportal.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bhsphere.lmsportal.Model.Course;

@Repository
public interface CourseRepository extends JpaRepository<Course,Long> {
    List<Course> findByTitleContainingIgnoreCase(String title);
}
