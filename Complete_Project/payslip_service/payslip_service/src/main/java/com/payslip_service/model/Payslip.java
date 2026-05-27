package com.payslip_service.model;


public class Payslip {

    private int employeeId;
    private String employeeName;
    private int daysPresent;
    private double totalSalary;

    public Payslip() {
    }

    public Payslip(
            int employeeId,
            String employeeName,
            int daysPresent,
            double totalSalary) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.daysPresent = daysPresent;
        this.totalSalary = totalSalary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public int getDaysPresent() {
        return daysPresent;
    }

    public double getTotalSalary() {
        return totalSalary;
    }
}