package com.day6minibugtracker.services;

import java.util.ArrayList;
import java.util.List;

import com.day6minibugtracker.exceptions.EmptyTitleException;
import com.day6minibugtracker.exceptions.InvalidSeverityException;
import com.day6minibugtracker.models.Bug;
import com.day6minibugtracker.models.Issue;

public class IssueService {

    private List<Issue> issues = new ArrayList<>();

    public void addIssue(Issue issue)
            throws InvalidSeverityException, EmptyTitleException {

        if (issue == null) {
            throw new IllegalArgumentException("Issue cannot be null");
        }

        if (issue.getTitle() == null || issue.getTitle().trim().isEmpty()) {
            throw new EmptyTitleException("Issue title cannot be empty");
        }

        if (issue instanceof Bug) {
            Bug bug = (Bug) issue;
            String severity = bug.getSeverity();

            if (!(severity.equalsIgnoreCase("Low") ||
                    severity.equalsIgnoreCase("Medium") ||
                    severity.equalsIgnoreCase("High"))) {

                throw new InvalidSeverityException(
                        "Severity must be Low, Medium, or High");
            }
        }

        issues.add(issue);
        System.out.println("Issue added successfully!");
    }

    public void displayAllIssues() {

        if (issues.isEmpty()) {
            System.out.println("No issues available in memory.");
            return;
        }

        System.out.println("\n===== In-Memory Issues =====");
        for (Issue issue : issues) {
            issue.displayDetails();
        }
    }

    public List<Issue> getIssuesByType(String type) {

        List<Issue> filteredIssues = new ArrayList<>();

        for (Issue issue : issues) {
            if (issue.getType().equalsIgnoreCase(type)) {
                filteredIssues.add(issue);
            }
        }

        return filteredIssues;
    }

    public int getIssueCount() {
        return issues.size();
    }
}
