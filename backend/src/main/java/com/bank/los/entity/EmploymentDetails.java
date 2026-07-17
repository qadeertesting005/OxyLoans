package com.bank.los.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "employment_details")
public class EmploymentDetails {

    @Id
    @Column(name = "customer_id")
    private Long customerId;

    @OneToOne
    @MapsId
    @JoinColumn(name = "customer_id")
    private Customer customer;

    private String occupation;
    @Column(name = "company_name")
    private String companyName;
    @Column(name = "company_address")
    private String companyAddress;
    private String designation;
    private String department;
    @Column(name = "employee_no")
    private String employeeNo;
    @Column(name = "office_phone_no")
    private String officePhoneNo;
    private String ext;
    private String fax;
    @Column(name = "years_in_current_company")
    private BigDecimal yearsInCurrentCompany;
    @Column(name = "previous_employment_history", columnDefinition = "TEXT")
    private String previousEmploymentHistory;
    @Column(name = "total_length_of_service")
    private BigDecimal totalLengthOfService;

    public Long getCustomerId() { return customerId; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; this.customerId = customer != null ? customer.getCustomerId() : null; }

    public String getOccupation() { return occupation; }
    public void setOccupation(String v) { this.occupation = v; }
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String v) { this.companyName = v; }
    public String getCompanyAddress() { return companyAddress; }
    public void setCompanyAddress(String v) { this.companyAddress = v; }
    public String getDesignation() { return designation; }
    public void setDesignation(String v) { this.designation = v; }
    public String getDepartment() { return department; }
    public void setDepartment(String v) { this.department = v; }
    public String getEmployeeNo() { return employeeNo; }
    public void setEmployeeNo(String v) { this.employeeNo = v; }
    public String getOfficePhoneNo() { return officePhoneNo; }
    public void setOfficePhoneNo(String v) { this.officePhoneNo = v; }
    public String getExt() { return ext; }
    public void setExt(String v) { this.ext = v; }
    public String getFax() { return fax; }
    public void setFax(String v) { this.fax = v; }
    public BigDecimal getYearsInCurrentCompany() { return yearsInCurrentCompany; }
    public void setYearsInCurrentCompany(BigDecimal v) { this.yearsInCurrentCompany = v; }
    public String getPreviousEmploymentHistory() { return previousEmploymentHistory; }
    public void setPreviousEmploymentHistory(String v) { this.previousEmploymentHistory = v; }
    public BigDecimal getTotalLengthOfService() { return totalLengthOfService; }
    public void setTotalLengthOfService(BigDecimal v) { this.totalLengthOfService = v; }
}
