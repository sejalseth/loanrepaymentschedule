package com.example.loanschdule.service;

import com.example.loanschdule.dto.LoanRequest;
import com.example.loanschdule.dto.ScheduleEntry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class LoanService {

    public List<ScheduleEntry> calculateSchedule(LoanRequest request) {

        double principal = request.getLoanAmount();
        int tenureMonths = request.getTenure();
        double annualRate = request.getRateOfInterest();

        double tenureYears = tenureMonths / 12.0;

        double totalInterest = (principal * annualRate * tenureYears) / 100;

        double totalPayable = principal + totalInterest;

        // Decide installments (monthly/weekly)
        int totalInstallments;
        if ("WEEKLY".equalsIgnoreCase(request.getRepaymentType())) {
            totalInstallments = tenureMonths * 4; // approx 4 weeks per month
        } else {
            totalInstallments = tenureMonths; // monthly
        }

        // EMI = Total Payable ÷ Installments
        double emiAmount = totalPayable / totalInstallments;

        List<ScheduleEntry> repaymentPlan = new ArrayList<>();
        LocalDate startDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        // Loop through each installment
        double balance = totalPayable;
        for (int i = 1; i <= totalInstallments; i++) {

            LocalDate dueDate;
            if ("WEEKLY".equalsIgnoreCase(request.getRepaymentType())) {
                dueDate = startDate.plusWeeks(i);
            } else {
                dueDate = startDate.plusMonths(i);
            }

            balance -= emiAmount;

            ScheduleEntry entry = new ScheduleEntry(
                    i,
                    dueDate.format(formatter),
                    dueDate.getDayOfWeek().toString(),
                    round(balance + emiAmount), // Opening balance
                    round(totalInterest / totalInstallments), // Equal interest share
                    round(emiAmount), // EMI
                    round(Math.max(balance, 0)) // Closing balance (avoid negative)
            );

            repaymentPlan.add(entry);
        }

        return repaymentPlan;
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
