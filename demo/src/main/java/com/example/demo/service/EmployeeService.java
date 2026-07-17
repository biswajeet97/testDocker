package com.example.demo.service;

import com.example.demo.entity.Employee;
import com.example.demo.repo.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;
    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public List<Employee> getAllEmployee() {
        return repo.findAll();
    }

    public void saveAllEmployee() {
        List<Employee> empList = Arrays.asList(
                new Employee("a","dev",5000.0),
                new Employee("b","dev",5000.0),
                new Employee("c","test",5000.0),
                new Employee("d","test",5000.0),
                new Employee("e","admin",5000.0)
        );

        repo.saveAll(empList);
    }
}
