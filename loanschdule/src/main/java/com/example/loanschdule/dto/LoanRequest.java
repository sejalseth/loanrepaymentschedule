package com.example.loanschdule.dto;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LoanRequest {
    // getters and setters

    @NotNull(message = "Loan amount is required")
    @Min(value = 1, message = "Loan amount must be greater than 0")
    private double loanAmount;

    @NotNull(message = "Tenure is required")
    @Min(value = 1, message = "Tenure must be greater than 0")
    private int tenure; // in months

    @NotNull(message = "Rate of interest is required")
    private double rateOfInterest; // annual ROI

    private String repaymentType; // Weekly or Monthly

}
