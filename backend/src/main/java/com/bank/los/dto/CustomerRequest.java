package com.bank.los.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class CustomerRequest {

    @NotBlank
    private String createdBy; // Bank Officer ID / name

    @NotNull @Valid
    private PersonalDetailsDto personalDetails;

    @NotNull @Valid
    private CommunicationDetailsDto communicationDetails;

    @Valid
    private EmploymentDetailsDto employmentDetails;

    @NotNull @Valid
    private IncomeExpenseDetailsDto incomeExpenseDetails;

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
    public PersonalDetailsDto getPersonalDetails() { return personalDetails; }
    public void setPersonalDetails(PersonalDetailsDto v) { this.personalDetails = v; }
    public CommunicationDetailsDto getCommunicationDetails() { return communicationDetails; }
    public void setCommunicationDetails(CommunicationDetailsDto v) { this.communicationDetails = v; }
    public EmploymentDetailsDto getEmploymentDetails() { return employmentDetails; }
    public void setEmploymentDetails(EmploymentDetailsDto v) { this.employmentDetails = v; }
    public IncomeExpenseDetailsDto getIncomeExpenseDetails() { return incomeExpenseDetails; }
    public void setIncomeExpenseDetails(IncomeExpenseDetailsDto v) { this.incomeExpenseDetails = v; }

    // ---------- Nested DTOs (one per LOS tab) ----------

    public static class PersonalDetailsDto {
        @NotBlank public String firstName;
        public String middleName;
        @NotBlank public String lastName;
        public String fatherName;
        @NotNull public String dateOfBirth; // ISO yyyy-MM-dd
        public String gender;
        public String panNo;
        public String passportNo;
        public String passportExpiryDate;
        public String maritalStatus;
        public Integer noOfDependents;
        public String ageOfDependents;
        public String nationality;
        public String residentialStatus;
        public String religion;
        public String educationalQualification;
        public Boolean earningMemberInFamily;
        public BigDecimal lengthOfRelationshipYears;
        public String existingBorrowerStatus;
        public Boolean isStaff;
        public String staffAccountNo;
        public BigDecimal depositsWithBank;
    }

    public static class CommunicationDetailsDto {
        public String currentAddressLine1;
        public String currentAddressLine2;
        public String currentCity;
        public String currentState;
        public String currentPincode;
        public String currentResidenceOwnership;
        public BigDecimal livingDurationYears;
        public String permanentAddressLine1;
        public String permanentAddressLine2;
        public String permanentCity;
        public String permanentState;
        public String permanentPincode;
        @NotBlank public String mobileNo;
        public String landlineNo;
        public String emailId;
    }

    public static class EmploymentDetailsDto {
        public String occupation;
        public String companyName;
        public String companyAddress;
        public String designation;
        public String department;
        public String employeeNo;
        public String officePhoneNo;
        public String ext;
        public String fax;
        public BigDecimal yearsInCurrentCompany;
        public String previousEmploymentHistory;
        public BigDecimal totalLengthOfService;
    }

    public static class IncomeExpenseDetailsDto {
        @NotNull public BigDecimal monthlyIncome;
        public BigDecimal otherIncome;
        public BigDecimal monthlyExpenses;
        public BigDecimal savings;
        public BigDecimal emiPayment;
        public String stabilityOfIncome;
    }
}
