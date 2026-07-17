package com.bank.los.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "personal_details")
public class PersonalDetails {

    @Id
    @Column(name = "customer_id")
    private Long customerId;

    @OneToOne
    @MapsId
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "middle_name")
    private String middleName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "father_name")
    private String fatherName;

    @Column(name = "date_of_birth", nullable = false)
    private LocalDate dateOfBirth;

    private String gender;

    @Column(name = "pan_no")
    private String panNo;

    @Column(name = "passport_no")
    private String passportNo;

    @Column(name = "passport_expiry_date")
    private LocalDate passportExpiryDate;

    @Column(name = "marital_status")
    private String maritalStatus;

    @Column(name = "no_of_dependents")
    private Integer noOfDependents = 0;

    @Column(name = "age_of_dependents")
    private String ageOfDependents;

    private String nationality;

    @Column(name = "residential_status")
    private String residentialStatus;

    private String religion;

    @Column(name = "educational_qualification")
    private String educationalQualification;

    @Column(name = "earning_member_in_family")
    private Boolean earningMemberInFamily = false;

    @Column(name = "length_of_relationship_years")
    private BigDecimal lengthOfRelationshipYears;

    @Column(name = "existing_borrower_status")
    private String existingBorrowerStatus;

    @Column(name = "is_staff")
    private Boolean isStaff = false;

    @Column(name = "staff_account_no")
    private String staffAccountNo;

    @Column(name = "deposits_with_bank")
    private BigDecimal depositsWithBank;

    // Getters and setters
    public Long getCustomerId() { return customerId; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; this.customerId = customer != null ? customer.getCustomerId() : null; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getMiddleName() { return middleName; }
    public void setMiddleName(String middleName) { this.middleName = middleName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getFatherName() { return fatherName; }
    public void setFatherName(String fatherName) { this.fatherName = fatherName; }

    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getPanNo() { return panNo; }
    public void setPanNo(String panNo) { this.panNo = panNo; }

    public String getPassportNo() { return passportNo; }
    public void setPassportNo(String passportNo) { this.passportNo = passportNo; }

    public LocalDate getPassportExpiryDate() { return passportExpiryDate; }
    public void setPassportExpiryDate(LocalDate passportExpiryDate) { this.passportExpiryDate = passportExpiryDate; }

    public String getMaritalStatus() { return maritalStatus; }
    public void setMaritalStatus(String maritalStatus) { this.maritalStatus = maritalStatus; }

    public Integer getNoOfDependents() { return noOfDependents; }
    public void setNoOfDependents(Integer noOfDependents) { this.noOfDependents = noOfDependents; }

    public String getAgeOfDependents() { return ageOfDependents; }
    public void setAgeOfDependents(String ageOfDependents) { this.ageOfDependents = ageOfDependents; }

    public String getNationality() { return nationality; }
    public void setNationality(String nationality) { this.nationality = nationality; }

    public String getResidentialStatus() { return residentialStatus; }
    public void setResidentialStatus(String residentialStatus) { this.residentialStatus = residentialStatus; }

    public String getReligion() { return religion; }
    public void setReligion(String religion) { this.religion = religion; }

    public String getEducationalQualification() { return educationalQualification; }
    public void setEducationalQualification(String educationalQualification) { this.educationalQualification = educationalQualification; }

    public Boolean getEarningMemberInFamily() { return earningMemberInFamily; }
    public void setEarningMemberInFamily(Boolean earningMemberInFamily) { this.earningMemberInFamily = earningMemberInFamily; }

    public BigDecimal getLengthOfRelationshipYears() { return lengthOfRelationshipYears; }
    public void setLengthOfRelationshipYears(BigDecimal lengthOfRelationshipYears) { this.lengthOfRelationshipYears = lengthOfRelationshipYears; }

    public String getExistingBorrowerStatus() { return existingBorrowerStatus; }
    public void setExistingBorrowerStatus(String existingBorrowerStatus) { this.existingBorrowerStatus = existingBorrowerStatus; }

    public Boolean getIsStaff() { return isStaff; }
    public void setIsStaff(Boolean isStaff) { this.isStaff = isStaff; }

    public String getStaffAccountNo() { return staffAccountNo; }
    public void setStaffAccountNo(String staffAccountNo) { this.staffAccountNo = staffAccountNo; }

    public BigDecimal getDepositsWithBank() { return depositsWithBank; }
    public void setDepositsWithBank(BigDecimal depositsWithBank) { this.depositsWithBank = depositsWithBank; }
}
