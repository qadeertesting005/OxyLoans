package com.bank.los.dto;

import com.bank.los.entity.LoanApplication;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class LoanApplicationRequest {
    @NotNull(message = "Customer ID is required") @Positive public Long customerId;
    @NotBlank @Pattern(regexp = "^[A-Z0-9_-]{2,40}$", message = "Invalid loan product code") public String loanProductCode;
    @NotNull @DecimalMin(value = "0.01", message = "Loan amount must be greater than zero") @Digits(integer=13, fraction=2) public BigDecimal loanAmountRequested;
    @NotNull @DecimalMin(value = "0.01", message = "Project cost must be greater than zero") @Digits(integer=13, fraction=2) public BigDecimal projectCost;
    @NotNull public LoanApplication.InterestType interestType;
    @NotNull @DecimalMin(value = "0.01") @DecimalMax(value = "100.00", message = "Interest rate cannot exceed 100%") public BigDecimal interestRate;
    @NotNull @Min(0) @Max(120) public Integer initialHolidayPeriodMonths;
    @NotNull @Min(value = 1, message = "Loan period must be at least one month") @Max(600) public Integer loanPeriodMonths;
    @NotNull public LoanApplication.InstallmentPeriodicity installmentPeriodicity;
    @NotNull @DecimalMin("0.00") @DecimalMax("100.00") public BigDecimal marginRequiredPercent;
    @NotNull @DecimalMin("0.00") @DecimalMax("100.00") public BigDecimal marginOfferedPercent;
    @NotBlank @Size(max=100) @Pattern(regexp = "^(?!.*<[^>]+>)[A-Za-z0-9 &,.'()/\\-]{2,100}$", message = "Loan purpose contains invalid characters") public String loanPurpose;
    @NotBlank @Size(max=1000) @Pattern(regexp = "^(?!.*<[^>]+>)[A-Za-z0-9 &,.'()/%\\-\\r\\n]{10,1000}$", message = "Loan description contains invalid characters") public String loanDescription;
    @NotBlank @Size(max=100) @Pattern(regexp = "^(?!.*<[^>]+>)[A-Za-z0-9._@ -]{2,100}$", message = "Invalid user identifier") public String performedBy;
}
