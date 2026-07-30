package com.bank.los.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "loan_applications", uniqueConstraints = @UniqueConstraint(
        name = "uk_loan_application_customer_product_active", columnNames = {"customer_id", "loan_product_code", "status"}))
public class LoanApplication {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "loan_application_id") private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false, foreignKey = @ForeignKey(name = "fk_loan_application_customer"))
    private Customer customer;
    @Column(name = "loan_product_code", nullable = false, length = 40) private String loanProductCode;
    @Column(name = "loan_product_name", nullable = false, length = 100) private String loanProductName;
    @Column(name = "loan_amount_requested", nullable = false, precision = 15, scale = 2) private BigDecimal loanAmountRequested;
    @Column(name = "project_cost", nullable = false, precision = 15, scale = 2) private BigDecimal projectCost;
    @Enumerated(EnumType.STRING) @Column(name = "interest_type", nullable = false, length = 20) private InterestType interestType;
    @Column(name = "interest_rate", nullable = false, precision = 5, scale = 2) private BigDecimal interestRate;
    @Column(name = "initial_holiday_period_months", nullable = false) private Integer initialHolidayPeriodMonths;
    @Column(name = "loan_period_months", nullable = false) private Integer loanPeriodMonths;
    @Enumerated(EnumType.STRING) @Column(name = "installment_periodicity", nullable = false, length = 20) private InstallmentPeriodicity installmentPeriodicity;
    @Column(name = "margin_required_percent", nullable = false, precision = 5, scale = 2) private BigDecimal marginRequiredPercent;
    @Column(name = "margin_offered_percent", nullable = false, precision = 5, scale = 2) private BigDecimal marginOfferedPercent;
    @Column(name = "loan_purpose", nullable = false, length = 100) private String loanPurpose;
    @Column(name = "loan_description", nullable = false, length = 1000) private String loanDescription;
    @Column(nullable = false, length = 20) private String status = "ACTIVE";
    @Column(name = "created_by", nullable = false, length = 100) private String createdBy;
    @Column(name = "created_at", nullable = false, updatable = false) private LocalDateTime createdAt;
    @Column(name = "updated_by", length = 100) private String updatedBy;
    @Column(name = "updated_at", nullable = false) private LocalDateTime updatedAt;
    @PrePersist void onCreate() { createdAt = LocalDateTime.now(); updatedAt = createdAt; }
    @PreUpdate void onUpdate() { updatedAt = LocalDateTime.now(); }
    public enum InterestType { FIXED, FLOATING, HYBRID }
    public enum InstallmentPeriodicity { MONTHLY, QUARTERLY, HALF_YEARLY, YEARLY }
    public Long getId() { return id; } public Customer getCustomer() { return customer; } public void setCustomer(Customer v) { customer=v; }
    public String getLoanProductCode() { return loanProductCode; } public void setLoanProductCode(String v) { loanProductCode=v; }
    public String getLoanProductName() { return loanProductName; } public void setLoanProductName(String v) { loanProductName=v; }
    public BigDecimal getLoanAmountRequested() { return loanAmountRequested; } public void setLoanAmountRequested(BigDecimal v) { loanAmountRequested=v; }
    public BigDecimal getProjectCost() { return projectCost; } public void setProjectCost(BigDecimal v) { projectCost=v; }
    public InterestType getInterestType() { return interestType; } public void setInterestType(InterestType v) { interestType=v; }
    public BigDecimal getInterestRate() { return interestRate; } public void setInterestRate(BigDecimal v) { interestRate=v; }
    public Integer getInitialHolidayPeriodMonths() { return initialHolidayPeriodMonths; } public void setInitialHolidayPeriodMonths(Integer v) { initialHolidayPeriodMonths=v; }
    public Integer getLoanPeriodMonths() { return loanPeriodMonths; } public void setLoanPeriodMonths(Integer v) { loanPeriodMonths=v; }
    public InstallmentPeriodicity getInstallmentPeriodicity() { return installmentPeriodicity; } public void setInstallmentPeriodicity(InstallmentPeriodicity v) { installmentPeriodicity=v; }
    public BigDecimal getMarginRequiredPercent() { return marginRequiredPercent; } public void setMarginRequiredPercent(BigDecimal v) { marginRequiredPercent=v; }
    public BigDecimal getMarginOfferedPercent() { return marginOfferedPercent; } public void setMarginOfferedPercent(BigDecimal v) { marginOfferedPercent=v; }
    public String getLoanPurpose() { return loanPurpose; } public void setLoanPurpose(String v) { loanPurpose=v; }
    public String getLoanDescription() { return loanDescription; } public void setLoanDescription(String v) { loanDescription=v; }
    public String getStatus() { return status; } public void setStatus(String v) { status=v; }
    public String getCreatedBy() { return createdBy; } public void setCreatedBy(String v) { createdBy=v; }
    public LocalDateTime getCreatedAt() { return createdAt; } public String getUpdatedBy() { return updatedBy; } public void setUpdatedBy(String v) { updatedBy=v; } public LocalDateTime getUpdatedAt() { return updatedAt; }
}
