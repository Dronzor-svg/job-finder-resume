package com.kartik.jobfinder.controller;

import com.kartik.jobfinder.model.Job;
import com.kartik.jobfinder.model.JobMatchResponse;
import com.kartik.jobfinder.service.MatchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/match")
@CrossOrigin(origins = "http://localhost:4200")
public class MatchController {

    @Autowired
    private MatchService matchService;

    @PostMapping
    public List<JobMatchResponse> matchJobs(@RequestBody List<String> skills) {

        return matchService.matchJobs(skills);
    }
}