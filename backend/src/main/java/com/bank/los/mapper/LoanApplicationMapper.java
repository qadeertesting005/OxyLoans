package com.bank.los.mapper;
import com.bank.los.dto.LoanApplicationResponse;
import com.bank.los.entity.LoanApplication;
import org.springframework.stereotype.Component;
@Component public class LoanApplicationMapper {
 public LoanApplicationResponse toResponse(LoanApplication e) { return new LoanApplicationResponse(e.getId(), e.getCustomer().getCustomerId(), e.getCustomer().getCustomerCode(), e.getLoanProductCode(), e.getLoanProductName(), e.getLoanAmountRequested(), e.getProjectCost(), e.getInterestType(), e.getInterestRate(), e.getInitialHolidayPeriodMonths(), e.getLoanPeriodMonths(), e.getInstallmentPeriodicity(), e.getMarginRequiredPercent(), e.getMarginOfferedPercent(), e.getLoanPurpose(), e.getLoanDescription(), e.getStatus(), e.getCreatedBy(), e.getCreatedAt(), e.getUpdatedBy(), e.getUpdatedAt()); }
}
