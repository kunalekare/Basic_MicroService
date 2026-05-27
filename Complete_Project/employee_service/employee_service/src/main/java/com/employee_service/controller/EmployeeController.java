package com.employee_service.controller;
import org.springframework.web.bind.annotation.*;

import com.employee_service.model.Employee;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable int id) {

        return new Employee(
                id,
                "John",
                1000
        );
    }
}