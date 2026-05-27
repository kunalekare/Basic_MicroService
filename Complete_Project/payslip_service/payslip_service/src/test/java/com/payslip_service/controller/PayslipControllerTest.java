package com.payslip_service.controller;


import com.payslip_service.model.Attendance;
import com.payslip_service.model.Employee;
import com.payslip_service.model.Payslip;


import org.junit.jupiter.api.Test;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class PayslipControllerTest {

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private PayslipController payslipController;

    public PayslipControllerTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGeneratePayslip() {

        Employee employee =
                new Employee(1, "John", 1000);

        Attendance attendance =
                new Attendance(1, 25);

        when(restTemplate.getForObject(
                "http://localhost:8081/employee/1",
                Employee.class))
                .thenReturn(employee);

        when(restTemplate.getForObject(
                "http://localhost:8082/attendance/1",
                Attendance.class))
                .thenReturn(attendance);

        Payslip payslip =
                payslipController.generatePayslip(1);

        assertEquals(
                "John",
                payslip.getEmployeeName());

        assertEquals(
                25000,
                payslip.getTotalSalary());
    }
}