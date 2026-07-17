package com.bank.los.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "communication_details")
public class CommunicationDetails {

    @Id
    @Column(name = "customer_id")
    private Long customerId;

    @OneToOne
    @MapsId
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @Column(name = "current_address_line1")
    private String currentAddressLine1;
    @Column(name = "current_address_line2")
    private String currentAddressLine2;
    @Column(name = "current_city")
    private String currentCity;
    @Column(name = "current_state")
    private String currentState;
    @Column(name = "current_pincode")
    private String currentPincode;

    @Column(name = "current_residence_ownership")
    private String currentResidenceOwnership;
    @Column(name = "living_duration_years")
    private BigDecimal livingDurationYears;

    @Column(name = "permanent_address_line1")
    private String permanentAddressLine1;
    @Column(name = "permanent_address_line2")
    private String permanentAddressLine2;
    @Column(name = "permanent_city")
    private String permanentCity;
    @Column(name = "permanent_state")
    private String permanentState;
    @Column(name = "permanent_pincode")
    private String permanentPincode;

    @Column(name = "mobile_no", nullable = false)
    private String mobileNo;
    @Column(name = "landline_no")
    private String landlineNo;
    @Column(name = "email_id")
    private String emailId;

    public Long getCustomerId() { return customerId; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; this.customerId = customer != null ? customer.getCustomerId() : null; }

    public String getCurrentAddressLine1() { return currentAddressLine1; }
    public void setCurrentAddressLine1(String v) { this.currentAddressLine1 = v; }
    public String getCurrentAddressLine2() { return currentAddressLine2; }
    public void setCurrentAddressLine2(String v) { this.currentAddressLine2 = v; }
    public String getCurrentCity() { return currentCity; }
    public void setCurrentCity(String v) { this.currentCity = v; }
    public String getCurrentState() { return currentState; }
    public void setCurrentState(String v) { this.currentState = v; }
    public String getCurrentPincode() { return currentPincode; }
    public void setCurrentPincode(String v) { this.currentPincode = v; }
    public String getCurrentResidenceOwnership() { return currentResidenceOwnership; }
    public void setCurrentResidenceOwnership(String v) { this.currentResidenceOwnership = v; }
    public BigDecimal getLivingDurationYears() { return livingDurationYears; }
    public void setLivingDurationYears(BigDecimal v) { this.livingDurationYears = v; }
    public String getPermanentAddressLine1() { return permanentAddressLine1; }
    public void setPermanentAddressLine1(String v) { this.permanentAddressLine1 = v; }
    public String getPermanentAddressLine2() { return permanentAddressLine2; }
    public void setPermanentAddressLine2(String v) { this.permanentAddressLine2 = v; }
    public String getPermanentCity() { return permanentCity; }
    public void setPermanentCity(String v) { this.permanentCity = v; }
    public String getPermanentState() { return permanentState; }
    public void setPermanentState(String v) { this.permanentState = v; }
    public String getPermanentPincode() { return permanentPincode; }
    public void setPermanentPincode(String v) { this.permanentPincode = v; }
    public String getMobileNo() { return mobileNo; }
    public void setMobileNo(String v) { this.mobileNo = v; }
    public String getLandlineNo() { return landlineNo; }
    public void setLandlineNo(String v) { this.landlineNo = v; }
    public String getEmailId() { return emailId; }
    public void setEmailId(String v) { this.emailId = v; }
}
