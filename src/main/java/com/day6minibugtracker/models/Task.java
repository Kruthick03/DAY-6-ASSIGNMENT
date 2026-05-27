package com.day6minibugtracker.models;

public class Task extends Issue {
    private int estimatedHours;

    public Task() {
    }

    public Task(int id, String title, String assignedTo, int estimatedHours) {
        setId(id);
        setTitle(title);
        setAssignedTo(assignedTo);
        setEstimatedHours(estimatedHours);
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    public void setEstimatedHours(int estimatedHours) {
        if (estimatedHours <= 0) {
            throw new IllegalArgumentException("Estimated hours must be positive");
        }
        this.estimatedHours = estimatedHours;
    }

    @Override
    public String getType() {
        return "Task";
    }

    @Override
    public void displayDetails() {
        System.out.println("Task ID: " + getId());
        System.out.println("Title: " + getTitle());
        System.out.println("Assigned To: " + getAssignedTo());
        System.out.println("Estimated Hours: " + getEstimatedHours());
        System.out.println("--------------------------");
    }
}
