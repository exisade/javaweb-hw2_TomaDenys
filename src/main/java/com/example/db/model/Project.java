package com.example.db.model;

import java.time.LocalDate;

public class Project {

    private final int id;
    private final String name;
    private final String clientName;
    private final LocalDate startDate;
    private final LocalDate endDate;

    public Project(int id, String name, String clientName, LocalDate startDate, LocalDate endDate) {
        this.id = id;
        this.name = name;
        this.clientName = clientName;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getClientName() {
        return clientName;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    @Override
    public String toString() {
        return "Project{id=" + id + ", name='" + name + "', clientName='" + clientName
                + "', startDate=" + startDate + ", endDate=" + endDate + "}";
    }
}
