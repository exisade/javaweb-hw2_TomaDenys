package com.example.db.model;

public class ProjectWithoutWorkers {

    private final int id;
    private final String name;

    public ProjectWithoutWorkers(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "ProjectWithoutWorkers{id=" + id + ", name='" + name + "'}";
    }
}
