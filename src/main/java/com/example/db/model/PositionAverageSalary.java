package com.example.db.model;

import java.math.BigDecimal;

public class PositionAverageSalary {

    private final String position;
    private final BigDecimal averageSalary;

    public PositionAverageSalary(String position, BigDecimal averageSalary) {
        this.position = position;
        this.averageSalary = averageSalary;
    }

    public String getPosition() {
        return position;
    }

    public BigDecimal getAverageSalary() {
        return averageSalary;
    }

    @Override
    public String toString() {
        return "PositionAverageSalary{position='" + position + "', averageSalary=" + averageSalary + "}";
    }
}
