package com.kartik.jobfinder.service;

import com.kartik.jobfinder.util.ResumeParser;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Service
public class ResumeService {

    private static final List<String> SKILLS = List.of(
            "java",
            "spring",
            "mysql",
            "python",
            "react",
            "angular",
            "docker",
            "aws"
    );

    public List<String> extractSkills(File file) throws Exception {

        String text = ResumeParser.extractText(file).toLowerCase();

        List<String> foundSkills = new ArrayList<>();

        for (String skill : SKILLS) {

            if (text.contains(skill)) {
                foundSkills.add(skill);
            }

        }

        return foundSkills;

    }

}