package com.bhsphere.lmsportal.Model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Course {
    @Id
    @GeneratedValue
    Long id;
    @NotBlank(message = "title can't be blank")
    String title;
    String description;
    @NotBlank(message = "type cannot be unassigned")
    String category;
}
