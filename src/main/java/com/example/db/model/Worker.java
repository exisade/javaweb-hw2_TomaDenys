package com.example.db.model;

import java.math.BigDecimal;

public class Worker {

    private final int id;
    private final String name;
    private final String position;
    private final BigDecimal salary;

    public Worker(int id, String name, String position, BigDecimal salary) {
        this.id = id;
        this.name = name;
        this.position = position;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Worker{id=" + id + ", name='" + name + "', position='" + position + "', salary=" + salary + "}";
    }
}
