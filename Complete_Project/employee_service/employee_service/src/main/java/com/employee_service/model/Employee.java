package com.employee_service.model;

public class Employee {

    private int id;
    private String name;
    private double salaryPerDay;

    public Employee() {
    }

    public Employee(int id, String name, double salaryPerDay) {
        this.id = id;
        this.name = name;
        this.salaryPerDay = salaryPerDay;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalaryPerDay() {
        return salaryPerDay;
    }
}