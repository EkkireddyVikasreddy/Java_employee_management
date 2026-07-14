package EmployeeManagement.agentic.service;

import EmployeeManagement.agentic.entity.Employee;
import EmployeeManagement.agentic.repository.EmployeeRepository;


import java.util.List;
public class EmployeeServiceImpl implements EmployeeService{
private final EmployeeRepository repo=new EmployeeRepository();
public List<Employee> getAll(){return repo.findAll();}
public Employee save(Employee e){return repo.save(e);}}