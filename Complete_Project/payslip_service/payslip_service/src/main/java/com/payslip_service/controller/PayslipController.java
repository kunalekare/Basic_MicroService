package com.payslip_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.client.RestTemplate;

import com.payslip_service.model.Attendance;
import com.payslip_service.model.Employee;
import com.payslip_service.model.Payslip;

@RestController
@RequestMapping("/payslip")
public class PayslipController {

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/{id}")
    public Payslip generatePayslip(
            @PathVariable int id) {

        Employee employee =
                restTemplate.getForObject(
                        "http://localhost:8081/employee/" + id,
                        Employee.class
                );

        Attendance attendance =
                restTemplate.getForObject(
                        "http://localhost:8082/attendance/" + id,
                        Attendance.class
                );

        double totalSalary =
                employee.getSalaryPerDay()
                        * attendance.getDaysPresent();

        return new Payslip(
                employee.getId(),
                employee.getName(),
                attendance.getDaysPresent(),
                totalSalary
        );
    }
}