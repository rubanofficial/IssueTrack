package com.issuetrack.issuetrack.service;

import com.issuetrack.issuetrack.model.Issue;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class IssueService {

    private final List<Issue> issues = new CopyOnWriteArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(4);

    public IssueService() {
        issues.add(new Issue(1L, "Login button not working", "Clicking login does nothing on mobile", "OPEN", "HIGH"));
        issues.add(new Issue(2L, "Fix navbar alignment", "Logo overlaps menu items on small screens", "IN_PROGRESS", "MEDIUM"));
        issues.add(new Issue(3L, "Update footer copyright year", "Change year from 2025 to 2026", "CLOSED", "LOW"));
    }

    public List<Issue> getAllIssues() {
        return issues;
    }

    public Issue getIssueById(Long id) {
        for (Issue issue : issues) {
            if (issue.getId().equals(id)) {
                return issue;
            }
        }
        return null;
    }

    public Issue createIssue(Issue issue) {
        issue.setId(idCounter.getAndIncrement());
        issues.add(issue);
        return issue;
    }

    public Issue updateIssue(Long id, Issue updatedIssue) {
        for (Issue existing : issues) {
            if (existing.getId().equals(id)) {
                existing.setTitle(updatedIssue.getTitle());
                existing.setDescription(updatedIssue.getDescription());
                existing.setStatus(updatedIssue.getStatus());
                existing.setPriority(updatedIssue.getPriority());
                return existing;
            }
        }
        return null;
    }

    public boolean deleteIssue(Long id) {
        return issues.removeIf(issue -> issue.getId().equals(id));
    }
}
