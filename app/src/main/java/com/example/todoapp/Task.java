package com.example.todoapp;

public class Task {
    private long id;
    private String text;
    private boolean completed;

    public Task(String text) {
        this.id = System.currentTimeMillis();
        this.text = text;
        this.completed = false;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getText() { return text; }
    public boolean isCompleted() { return completed; }
    // test
    
    public void setCompleted(boolean completed) { this.completed = completed; }
}