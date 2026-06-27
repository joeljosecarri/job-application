package com.embarkx.firstJobApp.company;

import com.embarkx.firstJobApp.job.Job;
import com.embarkx.firstJobApp.review.Review;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@Entity
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long companyId;
    private String companyName;

    @JsonIgnore
    @OneToMany(mappedBy ="company")
    private List<Job> jobs;

    @OneToMany(mappedBy ="company")
    private List<Review> reviews;

    public Company() {
    }

}
