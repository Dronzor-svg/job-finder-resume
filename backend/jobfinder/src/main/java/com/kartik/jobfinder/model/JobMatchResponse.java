package com.kartik.jobfinder.model;

public class JobMatchResponse {

    private String title;
    private String company;
    private int matchPercentage;

    public JobMatchResponse(String title, String company, int matchPercentage) {
        this.title = title;
        this.company = company;
        this.matchPercentage = matchPercentage;
    }

    public String getTitle() {
        return title;
    }

    public String getCompany() {
        return company;
    }

    public int getMatchPercentage() {
        return matchPercentage;
    }
}