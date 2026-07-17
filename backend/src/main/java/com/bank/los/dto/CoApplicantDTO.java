package com.bank.los.dto;

import com.bank.los.entity.CoApplicant;

import jakarta.validation.constraints.*;



import java.math.BigDecimal;
import java.time.LocalDate;


public class CoApplicantDTO {

    private Long id;

    @NotNull(message = "customerId is required")
    private Long customerId;

    @NotNull(message = "applicantType is required")
    private CoApplicant.ApplicantType applicantType;

    private String generatedCustomerId;

    // Personal Details
    @NotBlank(message = "firstName is required")
    private String firstName;
    private String middleName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String fatherName;

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFatherName() {
        return fatherName;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    private Integer age;
    private CoApplicant.Gender gender;
    private CoApplicant.MaritalStatus maritalStatus;
    private String nomineeName;
    private String nomineeRelation;

    // Communication Details
    @Pattern(regexp = "^[0-9]{6,15}$", message = "phoneNumber must be 6-15 digits")
    private String phoneNumber;

    @NotBlank(message = "mobileNumber is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "mobileNumber must be 10 digits")
    private String mobileNumber;

    @Email(message = "emailId must be valid")
    private String emailId;

    private String residenceAddress;
    private String officeAddress;
    private String permanentAddress;
    private String district;
    private String state;

    // Employment Details
    private CoApplicant.EmploymentType employmentType;
    private String companyName;
    private String designation;
    private String employmentOfficeAddress;

    @Min(value = 0, message = "experienceYears cannot be negative")
    private Integer experienceYears;


    @Min(value = 0, message = "experienceMonths cannot be negative")
    @Max(value = 11, message = "experienceMonths must be between 0 and 11")
    private Integer experienceMonths;

    // Income & Expenses
    @DecimalMin(value = "0.0", message = "monthlyIncome cannot be negative")
    private BigDecimal monthlyIncome;

    @DecimalMin(value = "0.0", message = "monthlyExpenses cannot be negative")
    private BigDecimal monthlyExpenses;

    @DecimalMin(value = "0.0", message = "emiPayment cannot be negative")
    private BigDecimal emiPayment;

    private String status;

    public String getPermanentAddress() {
        return permanentAddress;
    }

    public void setPermanentAddress(String permanentAddress) {
        this.permanentAddress = permanentAddress;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public @NotNull(message = "customerId is required") Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(@NotNull(message = "customerId is required") Long customerId) {
        this.customerId = customerId;
    }

    public @NotNull(message = "applicantType is required") CoApplicant.ApplicantType getApplicantType() {
        return applicantType;
    }

    public void setApplicantType(@NotNull(message = "applicantType is required") CoApplicant.ApplicantType applicantType) {
        this.applicantType = applicantType;
    }

    public String getGeneratedCustomerId() {
        return generatedCustomerId;
    }

    public void setGeneratedCustomerId(String generatedCustomerId) {
        this.generatedCustomerId = generatedCustomerId;
    }

    public @NotBlank(message = "firstName is required") String getFirstName() {
        return firstName;
    }

    public void setFirstName(@NotBlank(message = "firstName is required") String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public CoApplicant.Gender getGender() {
        return gender;
    }

    public void setGender(CoApplicant.Gender gender) {
        this.gender = gender;
    }

    public CoApplicant.MaritalStatus getMaritalStatus() {
        return maritalStatus;
    }

    public void setMaritalStatus(CoApplicant.MaritalStatus maritalStatus) {
        this.maritalStatus = maritalStatus;
    }

    public String getNomineeName() {
        return nomineeName;
    }

    public void setNomineeName(String nomineeName) {
        this.nomineeName = nomineeName;
    }

    public String getNomineeRelation() {
        return nomineeRelation;
    }

    public void setNomineeRelation(String nomineeRelation) {
        this.nomineeRelation = nomineeRelation;
    }

    public @Pattern(regexp = "^[0-9]{6,15}$", message = "phoneNumber must be 6-15 digits") String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(@Pattern(regexp = "^[0-9]{6,15}$", message = "phoneNumber must be 6-15 digits") String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public @NotBlank(message = "mobileNumber is required") @Pattern(regexp = "^[0-9]{10}$", message = "mobileNumber must be 10 digits") String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(@NotBlank(message = "mobileNumber is required") @Pattern(regexp = "^[0-9]{10}$", message = "mobileNumber must be 10 digits") String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public @Email(message = "emailId must be valid") String getEmailId() {
        return emailId;
    }

    public void setEmailId(@Email(message = "emailId must be valid") String emailId) {
        this.emailId = emailId;
    }

    public String getResidenceAddress() {
        return residenceAddress;
    }

    public void setResidenceAddress(String residenceAddress) {
        this.residenceAddress = residenceAddress;
    }

    public String getOfficeAddress() {
        return officeAddress;
    }

    public void setOfficeAddress(String officeAddress) {
        this.officeAddress = officeAddress;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public CoApplicant.EmploymentType getEmploymentType() {
        return employmentType;
    }

    public void setEmploymentType(CoApplicant.EmploymentType employmentType) {
        this.employmentType = employmentType;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getEmploymentOfficeAddress() {
        return employmentOfficeAddress;
    }

    public void setEmploymentOfficeAddress(String employmentOfficeAddress) {
        this.employmentOfficeAddress = employmentOfficeAddress;
    }

    public @Min(value = 0, message = "experienceYears cannot be negative") Integer getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(@Min(value = 0, message = "experienceYears cannot be negative") Integer experienceYears) {
        this.experienceYears = experienceYears;
    }

    public @Min(value = 0, message = "experienceMonths cannot be negative") @Max(value = 11, message = "experienceMonths must be between 0 and 11") Integer getExperienceMonths() {
        return experienceMonths;
    }

    public void setExperienceMonths(@Min(value = 0, message = "experienceMonths cannot be negative") @Max(value = 11, message = "experienceMonths must be between 0 and 11") Integer experienceMonths) {
        this.experienceMonths = experienceMonths;
    }

    public @DecimalMin(value = "0.0", message = "monthlyIncome cannot be negative") BigDecimal getMonthlyIncome() {
        return monthlyIncome;
    }

    public void setMonthlyIncome(@DecimalMin(value = "0.0", message = "monthlyIncome cannot be negative") BigDecimal monthlyIncome) {
        this.monthlyIncome = monthlyIncome;
    }

    public @DecimalMin(value = "0.0", message = "monthlyExpenses cannot be negative") BigDecimal getMonthlyExpenses() {
        return monthlyExpenses;
    }

    public void setMonthlyExpenses(@DecimalMin(value = "0.0", message = "monthlyExpenses cannot be negative") BigDecimal monthlyExpenses) {
        this.monthlyExpenses = monthlyExpenses;
    }

    public @DecimalMin(value = "0.0", message = "emiPayment cannot be negative") BigDecimal getEmiPayment() {
        return emiPayment;
    }

    public void setEmiPayment(@DecimalMin(value = "0.0", message = "emiPayment cannot be negative") BigDecimal emiPayment) {
        this.emiPayment = emiPayment;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
