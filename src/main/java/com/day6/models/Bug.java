package com.day6.models;

import com.day6.exceptions.EmptyTitleException;
import com.day6.exceptions.InvalidSeverityException;

public class Bug extends Issue {
    private enum Severity {
        LOW, MEDIUM, HIGH
    }
    private Severity severity;

    public Bug(int id, String title, User assignedTo, String severityStr) 
    throws EmptyTitleException, InvalidSeverityException {
        super(id, title, assignedTo);

        if(title ==null || title.trim().isEmpty()) {
            throw new EmptyTitleException("Title cannot be empty");
        }

        if(severityStr == null || (!severityStr.equalsIgnoreCase("LOW") && 
        !severityStr.equalsIgnoreCase("MEDIUM") && 
        !severityStr.equalsIgnoreCase("HIGH"))) {
            throw new InvalidSeverityException("Invalid severity level: " + severityStr);
        }
        this.severity = Severity.valueOf(severityStr.toUpperCase());
    }
    public String getSeverity() {
        return severity.toString();
    }

    @Override
    public String getType() {
       return "Bug";
    }

    @Override
    public void displayDetails() {
        System.out.println("Issue Type:" + getType());
        System.out.println("ID: " + getId());
        System.out.println("Title: " + getTitle());
        System.out.println("Assigned To: " + getAssignedTo().getUserName());
        System.out.println("Severity: " + getSeverity());
    }
}
