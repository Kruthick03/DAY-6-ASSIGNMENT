package com.day6minibugtracker.models;

public class Bug extends Issue {
    private String severity;
    private static final String[] VALID_SEVERITIES = {"Low", "Medium", "High"};

    public Bug() {
    }

    public Bug(int id, String title, String assignedTo, String severity) {
        setId(id);
        setTitle(title);
        setAssignedTo(assignedTo);
        setSeverity(severity);
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        if (severity == null || severity.trim().isEmpty()) {
            throw new IllegalArgumentException("Severity cannot be empty");
        }
        if (!isValidSeverity(severity)) {
            throw new IllegalArgumentException("Severity must be Low, Medium, or High");
        }
        this.severity = severity;
    }

    private static boolean isValidSeverity(String severity) {
        for (String valid : VALID_SEVERITIES) {
            if (valid.equalsIgnoreCase(severity)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String getType() {
        return "Bug";
    }

    @Override
    public void displayDetails() {
        System.out.println("Bug ID: " + getId());
        System.out.println("Title: " + getTitle());
        System.out.println("Assigned To: " + getAssignedTo());
        System.out.println("Severity: " + getSeverity());
        System.out.println("--------------------------");
    }
}
