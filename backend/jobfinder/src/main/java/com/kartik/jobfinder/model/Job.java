package com.kartik.jobfinder.model;

import jakarta.persistence.*;

@Entity
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String company;

    private String skillsRequired;

    private String location;

    public Long getId() { return id; }

    public String getTitle() { return title; }

    public void setTitle(String title) { this.title = title; }

    public String getCompany() { return company; }

    public void setCompany(String company) { this.company = company; }

    public String getSkillsRequired() { return skillsRequired; }

    public void setSkillsRequired(String skillsRequired) { this.skillsRequired = skillsRequired; }

    public String getLocation() { return location; }

    public void setLocation(String location) { this.location = location; }
}