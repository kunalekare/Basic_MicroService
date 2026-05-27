package com.attendance_service.model;

public class Attendance {

    private int employeeId;
    private int daysPresent;

    public Attendance() {
    }

    public Attendance(int employeeId, int daysPresent) {
        this.employeeId = employeeId;
        this.daysPresent = daysPresent;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public int getDaysPresent() {
        return daysPresent;
    }
}
