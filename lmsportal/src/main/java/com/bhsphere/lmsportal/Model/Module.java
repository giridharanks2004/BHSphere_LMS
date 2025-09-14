package com.bhsphere.lmsportal.Model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;
@Entity
@Data
public class Module {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false)
    public int sno;
    @Column(nullable = false,unique = true)
    public String title;
    public String description;
    @ManyToOne
    @JoinColumn(name = "course_id")
    public Course course;

    @OneToMany(mappedBy = "module" , cascade = CascadeType.ALL , orphanRemoval = true)
    @JsonManagedReference
    private List<Quiz> quizList = new ArrayList<>();

    public void addQuiz(Quiz quiz){
        quiz.setModule(this);
        quizList.add(quiz);
    }

    public void removeQuiz(Quiz quiz){
        quiz.setModule(null);
        quizList.remove(quiz);
    }

}
