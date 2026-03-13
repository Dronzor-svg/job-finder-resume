package com.kartik.jobfinder.service;

import com.kartik.jobfinder.model.Job;
import com.kartik.jobfinder.model.JobMatchResponse;
import com.kartik.jobfinder.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class MatchService {

    @Autowired
    private JobRepository jobRepository;

    public List<JobMatchResponse> matchJobs(List<String> userSkills) {

        List<Job> jobs = jobRepository.findAll();

        List<JobMatchResponse> result = new ArrayList<>();

        for (Job job : jobs) {

            String[] jobSkills = job.getSkillsRequired().toLowerCase().split(",");

            int match = 0;

            for (String skill : jobSkills) {
                if (userSkills.contains(skill.trim())) {
                    match++;
                }
            }

            int percentage = (match * 100) / jobSkills.length;

            result.add(new JobMatchResponse(
                    job.getTitle(),
                    job.getCompany(),
                    percentage
            ));
        }

        return result;
    }
}