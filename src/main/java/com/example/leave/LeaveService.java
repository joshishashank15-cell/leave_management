package com.example.leave;

import java.time.temporal.ChronoUnit;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class LeaveService {

    private final LeaveRequestRepository leaves;
    private final EmployeeRepository employees;

    public LeaveService(LeaveRequestRepository leaves, EmployeeRepository employees) {
        this.leaves = leaves;
        this.employees = employees;
    }

    public LeaveRequest apply(LeaveRequest request) {
        if (request.getEmployeeId() == null || request.getStartDate() == null
                || request.getEndDate() == null
                || request.getEndDate().isBefore(request.getStartDate())) {
            throw error("Check employee ID and dates");
        }
        checkBalance(findEmployee(request.getEmployeeId()), request);
        if (leaves.existsByEmployeeIdAndStatusNotAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                request.getEmployeeId(), LeaveRequest.Status.REJECTED,
                request.getEndDate(), request.getStartDate())) {
            throw error("Dates overlap another leave");
        }
        request.setStatus(LeaveRequest.Status.PENDING);
        return leaves.save(request);
    }

    @Transactional
    public LeaveRequest decide(Long id, boolean approve) {
        LeaveRequest request = leaves.findById(id)
                .orElseThrow(() -> error("Leave request not found"));
        if (request.getStatus() != LeaveRequest.Status.PENDING) {
            throw error("Already decided");
        }
        if (approve) {
            Employee employee = findEmployee(request.getEmployeeId());
            int days = checkBalance(employee, request);
            employee.setLeaveBalance(employee.getLeaveBalance() - days);
            employees.save(employee);
        }
        request.setStatus(approve ? LeaveRequest.Status.APPROVED
                : LeaveRequest.Status.REJECTED);
        return leaves.save(request);
    }

    private Employee findEmployee(Long id) {
        return employees.findById(id)
                .orElseThrow(() -> error("Employee not found"));
    }

    private int checkBalance(Employee employee, LeaveRequest request) {
        long days = ChronoUnit.DAYS.between(
                request.getStartDate(), request.getEndDate()) + 1;
        if (days > employee.getLeaveBalance()) {
            throw error("Not enough leave balance");
        }
        return (int) days;
    }

    private ResponseStatusException error(String message) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }
}