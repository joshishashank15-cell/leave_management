package com.example.leave;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeRepository repository;

    public EmployeeController(EmployeeRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Employee> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public Employee add(@RequestBody Employee employee) {
        return repository.save(employee);
    }
    @GetMapping("/{id}")
    public Employee getOne(@PathVariable Long id) {
        return repository.findById(id).orElseThrow();
    }
}