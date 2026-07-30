package com.bank.los.dto;
import com.bank.los.entity.LoanApplication;
import java.math.BigDecimal;
import java.time.LocalDateTime;
public record LoanApplicationResponse(Long id, Long customerId, String customerCode, String loanProductCode, String loanProductName, BigDecimal loanAmountRequested, BigDecimal projectCost, LoanApplication.InterestType interestType, BigDecimal interestRate, Integer initialHolidayPeriodMonths, Integer loanPeriodMonths, LoanApplication.InstallmentPeriodicity installmentPeriodicity, BigDecimal marginRequiredPercent, BigDecimal marginOfferedPercent, String loanPurpose, String loanDescription, String status, String createdBy, LocalDateTime createdAt, String updatedBy, LocalDateTime updatedAt) {}
