package com.bank.los.dto; import com.bank.los.entity.LoanAppraisal; import java.time.LocalDateTime; import java.util.Map;
public record LoanAppraisalResponse(Long id,Long loanApplicationId,String status,String createdBy,String modifiedBy,LocalDateTime createdAt,LocalDateTime modifiedAt,Map<String,Object> summary, LoanAppraisal appraisal) {}
