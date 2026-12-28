package com.example.leave;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/leaves")
public class LeaveController {

    private final LeaveService service;
    private final LeaveRequestRepository repository;

    public LeaveController(LeaveService service, LeaveRequestRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @GetMapping
    public List<LeaveRequest> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public LeaveRequest apply(@RequestBody LeaveRequest request) {
        return service.apply(request);
    }

    @PutMapping("/{id}/approve")
    public LeaveRequest approve(@PathVariable Long id) {
        return service.decide(id, true);
    }

    @PutMapping("/{id}/reject")
    public LeaveRequest reject(@PathVariable Long id) {
        return service.decide(id, false);
    }
}