package com.example.loanschdule.controller;

import com.example.loanschdule.dto.LoanRequest;
import com.example.loanschdule.dto.ScheduleEntry;
import com.example.loanschdule.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/loans")
public class LoanController {
    private final LoanService loanService;

    // Welcome endpoint
    @GetMapping("/")
    public String home() {
        return "Loan Repayment Calculator API is up and running!";
    }

    // Actual loan schedule API
    @PostMapping("/schedule")
    public List<ScheduleEntry> getSchedule(@RequestBody LoanRequest request) {
        return loanService.calculateSchedule(request);
    }

}
