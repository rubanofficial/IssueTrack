package com.issuetrack.issuetrack.service;

import com.issuetrack.issuetrack.model.Issue;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class IssueService {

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

        public Issue getIssueById(Long id) {
                for (Issue issue : getAllIssues()) {
                        if (issue.getId().equals(id)) {
                                return issue;
                        }
                }
                return null;
        }
}
