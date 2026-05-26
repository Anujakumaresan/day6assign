package com.day6.services;

import java.util.ArrayList;
import java.util.List;

import com.day6.exceptions.EmptyTitleException;
import com.day6.exceptions.InvalidSeverityException;
import com.day6.models.Bug;
import com.day6.models.Issue;

public class IssueService {

    private List<Issue> issues = new ArrayList<>();

   
    public void addIssue(Issue issue)
            throws InvalidSeverityException, EmptyTitleException {

        if (issue instanceof Bug) {

            Bug bug = (Bug) issue;

            if (bug.getTitle() == null ||
                bug.getTitle().trim().isEmpty()) {

                throw new EmptyTitleException(
                        "Bug title cannot be empty"
                );
            }

           
            String severity = bug.getSeverity().toString();

            if (!severity.equalsIgnoreCase("LOW") &&
                !severity.equalsIgnoreCase("MEDIUM") &&
                !severity.equalsIgnoreCase("HIGH")) {

                throw new InvalidSeverityException(
                        "Severity must be LOW, MEDIUM, or HIGH"
                );
            }
        }

        issues.add(issue);
        System.out.println("Issue added successfully!");
    }

   
    public void displayAllIssues() {

        if (issues.isEmpty()) {
            System.out.println("No issues available.");
            return;
        }

        for (Issue issue : issues) {
            issue.displayDetails();
            System.out.println("-------------------------");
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
}