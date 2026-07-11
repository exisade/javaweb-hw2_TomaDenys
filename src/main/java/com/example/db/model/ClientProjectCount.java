package com.example.db.model;

public class ClientProjectCount {

    private final String name;
    private final int projectCount;

    public ClientProjectCount(String name, int projectCount) {
        this.name = name;
        this.projectCount = projectCount;
    }

    public String getName() {
        return name;
    }

    public int getProjectCount() {
        return projectCount;
    }

    @Override
    public String toString() {
        return "ClientProjectCount{name='" + name + "', projectCount=" + projectCount + "}";
    }
}
