package EmployeeManagement.agentic.controller;

import EmployeeManagement.agentic.service.EmployeeService;
import EmployeeManagement.agentic.service.EmployeeServiceImpl;
import EmployeeManagement.agentic.entity.Employee;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/employees")
public class EmployeeController {
    EmployeeServiceImpl service = new EmployeeServiceImpl();

    @GetMapping
    public List<Employee> getAllEmployees() {
        List<Employee> employees;
        employees = service.getAll();
        return employees;
    }

    @PostMapping
    public Employee saveEmployee(@RequestBody Employee employee) {
        Employee emp = service.save(employee);
        return emp;
    }
}