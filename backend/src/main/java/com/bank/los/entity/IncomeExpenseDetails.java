package com.bank.los.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "income_expense_details")
public class IncomeExpenseDetails {

    @Id
    @Column(name = "customer_id")
    private Long customerId;

    @OneToOne
    @MapsId
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @Column(name = "monthly_income", nullable = false)
    private BigDecimal monthlyIncome;
    @Column(name = "other_income")
    private BigDecimal otherIncome = BigDecimal.ZERO;
    private BigDecimal monthlyExpenses;
    private BigDecimal savings;
    @Column(name = "emi_payment")
    private BigDecimal emiPayment = BigDecimal.ZERO;
    @Column(name = "stability_of_income")
    private String stabilityOfIncome;

    public Long getCustomerId() { return customerId; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; this.customerId = customer != null ? customer.getCustomerId() : null; }

    public BigDecimal getMonthlyIncome() { return monthlyIncome; }
    public void setMonthlyIncome(BigDecimal v) { this.monthlyIncome = v; }
    public BigDecimal getOtherIncome() { return otherIncome; }
    public void setOtherIncome(BigDecimal v) { this.otherIncome = v; }
    public BigDecimal getMonthlyExpenses() { return monthlyExpenses; }
    public void setMonthlyExpenses(BigDecimal v) { this.monthlyExpenses = v; }
    public BigDecimal getSavings() { return savings; }
    public void setSavings(BigDecimal v) { this.savings = v; }
    public BigDecimal getEmiPayment() { return emiPayment; }
    public void setEmiPayment(BigDecimal v) { this.emiPayment = v; }
    public String getStabilityOfIncome() { return stabilityOfIncome; }
    public void setStabilityOfIncome(String v) { this.stabilityOfIncome = v; }
}
