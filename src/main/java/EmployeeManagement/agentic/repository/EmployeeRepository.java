package EmployeeManagement.agentic.repository;


import EmployeeManagement.agentic.entity.Employee;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Repository
public class EmployeeRepository {
    private final Map<Long, Employee> db=new HashMap<>();
public List<Employee> findAll(){
    return new ArrayList<>(db.values());
}
public Employee save(Employee e){db.put(e.getId(),e);return e;}
public Employee findById(Long id){return db.get(id);}
public void delete(Long id){db.remove(id);}}