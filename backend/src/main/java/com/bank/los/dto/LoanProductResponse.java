package com.bank.los.dto;
import java.math.BigDecimal;
public record LoanProductResponse(String code, String name, BigDecimal defaultInterestRate, BigDecimal marginRequiredPercent, Integer maximumLoanPeriodMonths) {}
