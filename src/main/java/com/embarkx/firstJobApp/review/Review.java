package com.embarkx.firstJobApp.review;

import com.embarkx.firstJobApp.company.Company;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reviewId;
    private String reviewDescription;
    private double rating;

    @JsonIgnore
    @ManyToOne
    private Company company;

    public Review() {
    }
}
