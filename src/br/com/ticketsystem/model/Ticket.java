package br.com.ticketsystem.model;

import java.util.UUID;

public abstract class Ticket {

    private String id;
    private String title;
    private String description;
    private Priority priority;
    private Status status;
    private String createdBy;

    public Ticket(String title, String description,
                  Priority priority, String createdBy) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.createdBy = createdBy;
        this.status = Status.OPEN;
        this.id = UUID.randomUUID().toString();

    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Priority getPriority() {
        return priority;
    }

    public Status getStatus() {
        return status;
    }

    public String getDescription() {
        return description;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void displayDetails() {
        System.out.println("Ticket ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Description: " + description);
        System.out.println("Priority: " + priority);
        System.out.println("Created By: " + createdBy);
        System.out.println("Status: " + status);

    }
}
