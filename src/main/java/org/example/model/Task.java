package org.example.model;

public class Task {
    private int id;
    private String title;
    private String dueDate;
    private boolean completed;
    private static int nextId = 1;

    public Task() {
    }

    public Task(String title, String dueDate) {
        this.id = nextId++;
        this.title = title;
        this.dueDate = dueDate;
        this.completed = false;
    }

    public Task(int id, String title, String dueDate, boolean completed) {
        this.id = id;
        this.title = title;
        this.dueDate = dueDate;
        this.completed = completed;

        if (id >= nextId) nextId = id + 1;
    }

    public int getId() {  return id; }


    public String getTitle() {  return title; }


    public void setTitle(String title) {  this.title = title; }


    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) { this.dueDate = dueDate; }

    public boolean isCompleted() { return completed; }

    public void setCompleted(boolean completed) { this.completed = completed; }

    @Override
    public String toString() {
        return String.format("Task ID: %d | Title: %s | Due Date: %s | Completed: %s",
                id, title, dueDate, completed ? "Yes" : "No");
    }
}


