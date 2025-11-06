package com.employee.controller;

import com.employee.entity.AuthorizeRequest;
import com.employee.entity.Employee;
import com.employee.service.AccountingService;
import com.employee.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    EmployeeService employeeService;
    AccountingService accountingService;


    public EmployeeController(EmployeeService employeeService, AccountingService accountingService) {
        this.employeeService = employeeService;
        this.accountingService = accountingService;
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.findFromAll();
    }

    @PostMapping("/create")
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeService.saveEmployee(employee);
    }

    @PostMapping("/authorize")
    public ResponseEntity<?> authorizePayment(@RequestBody AuthorizeRequest authorizeRequest) {
        return accountingService.authorizePayment(authorizeRequest);
    }
}
