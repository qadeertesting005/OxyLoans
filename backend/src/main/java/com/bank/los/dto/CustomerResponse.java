package com.bank.los.dto;

import com.bank.los.entity.Customer;

public class CustomerResponse {
    public Long customerId;
    public String customerCode;
    public String status;
    public String createdBy;
    public String createdAt;
    public String firstName;
    public String lastName;
    public String mobileNo;
    public String emailId;

    public static CustomerResponse from(Customer c) {
        CustomerResponse r = new CustomerResponse();
        r.customerId = c.getCustomerId();
        r.customerCode = c.getCustomerCode();
        r.status = c.getStatus();
        r.createdBy = c.getCreatedBy();
        r.createdAt = c.getCreatedAt() != null ? c.getCreatedAt().toString() : null;
        if (c.getPersonalDetails() != null) {
            r.firstName = c.getPersonalDetails().getFirstName();
            r.lastName = c.getPersonalDetails().getLastName();
        }
        if (c.getCommunicationDetails() != null) {
            r.mobileNo = c.getCommunicationDetails().getMobileNo();
            r.emailId = c.getCommunicationDetails().getEmailId();
        }
        return r;
    }
}
