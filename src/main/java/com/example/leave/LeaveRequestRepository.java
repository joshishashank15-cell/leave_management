package com.example.leave;

import java.time.LocalDate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeaveRequestRepository
        extends JpaRepository<LeaveRequest, Long> {

    boolean existsByEmployeeIdAndStatusNotAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            Long employeeId, LeaveRequest.Status status,
            LocalDate endDate, LocalDate startDate);
}