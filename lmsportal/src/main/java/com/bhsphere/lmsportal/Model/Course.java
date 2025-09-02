package com.bhsphere.lmsportal.Model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
    public Long id;
    @NotBlank
    @NotNull(message = "title can't be blank")
    String title;
    String description;
    @NotBlank
    @NotNull(message = "category cannot be unassigned")
    String category;
}
