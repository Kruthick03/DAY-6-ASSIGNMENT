package com.day6minibugtracker.models;

public abstract class Issue {
    private int id;
    private String title;
    private String assignedTo;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive");
        }
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        this.title = title.trim();
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(String assignedTo) {
        if (assignedTo == null || assignedTo.trim().isEmpty()) {
            throw new IllegalArgumentException("AssignedTo cannot be empty");
        }
        this.assignedTo = assignedTo.trim();
    }

    public abstract String getType();

    public abstract void displayDetails();
}
