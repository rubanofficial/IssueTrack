package com.issuetrack.issuetrack.controller;

import com.issuetrack.issuetrack.model.Issue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class HealthController {

    @GetMapping("/issues")
    public List<Issue> getAllIssues() {
        List<Issue> issues = new ArrayList<>();

        issues.add(new Issue(
                1L,
                "Login button not working",
                "Clicking login does nothing on mobile",
                "OPEN",
                "HIGH"));
        issues.add(new Issue(
                2L,
                "Fix navbar alignment",
                "Logo overlaps menu items on small screens",
                "IN_PROGRESS",
                "MEDIUM"));
        issues.add(new Issue(
                3L,
                "Update footer copyright year",
                "Change year from 2025 to 2026",
                "CLOSED",
                "LOW"));

        return issues;
    }
}