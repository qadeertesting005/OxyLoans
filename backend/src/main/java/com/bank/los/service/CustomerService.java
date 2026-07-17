package com.bank.los.service;

import com.bank.los.dto.CustomerRequest;
import com.bank.los.dto.CustomerResponse;
import com.bank.los.entity.*;
import com.bank.los.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Year;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Transactional
    public CustomerResponse createCustomer(CustomerRequest req) {
        Customer customer = new Customer();
        customer.setCreatedBy(req.getCreatedBy());
        customer.setStatus("ACTIVE");
        customer.setCustomerCode(generateCustomerCode());

        customer.setPersonalDetails(mapPersonal(req.getPersonalDetails()));
        customer.setCommunicationDetails(mapCommunication(req.getCommunicationDetails()));
        if (req.getEmploymentDetails() != null) {
            customer.setEmploymentDetails(mapEmployment(req.getEmploymentDetails()));
        }
        customer.setIncomeExpenseDetails(mapIncomeExpense(req.getIncomeExpenseDetails()));

        Customer saved = customerRepository.save(customer);
        return CustomerResponse.from(saved);
    }

    public CustomerResponse getCustomer(Long customerId) {
        Customer c = customerRepository.findById(customerId)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found: " + customerId));
        return CustomerResponse.from(c);
    }

    // Mirrors the LOS "fetch existing customer from CBS" note - in a real
    // system this would call the Core Banking System integration client.
    public CustomerResponse getCustomerByCode(String customerCode) {
        Customer c = customerRepository.findByCustomerCode(customerCode)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found: " + customerCode));
        return CustomerResponse.from(c);
    }

    private String generateCustomerCode() {
        long seq = customerRepository.count() + 1;
        return String.format("CUST-%d-%06d", Year.now().getValue(), seq);
    }

    private PersonalDetails mapPersonal(CustomerRequest.PersonalDetailsDto d) {
        PersonalDetails p = new PersonalDetails();
        p.setFirstName(d.firstName);
        p.setMiddleName(d.middleName);
        p.setLastName(d.lastName);
        p.setFatherName(d.fatherName);
        p.setDateOfBirth(LocalDate.parse(d.dateOfBirth));
        p.setGender(d.gender);
        p.setPanNo(d.panNo);
        p.setPassportNo(d.passportNo);
        p.setPassportExpiryDate(d.passportExpiryDate != null ? LocalDate.parse(d.passportExpiryDate) : null);
        p.setMaritalStatus(d.maritalStatus);
        p.setNoOfDependents(d.noOfDependents);
        p.setAgeOfDependents(d.ageOfDependents);
        p.setNationality(d.nationality);
        p.setResidentialStatus(d.residentialStatus);
        p.setReligion(d.religion);
        p.setEducationalQualification(d.educationalQualification);
        p.setEarningMemberInFamily(d.earningMemberInFamily);
        p.setLengthOfRelationshipYears(d.lengthOfRelationshipYears);
        p.setExistingBorrowerStatus(d.existingBorrowerStatus);
        p.setIsStaff(d.isStaff);
        p.setStaffAccountNo(d.staffAccountNo);
        p.setDepositsWithBank(d.depositsWithBank);
        return p;
    }

    private CommunicationDetails mapCommunication(CustomerRequest.CommunicationDetailsDto d) {
        CommunicationDetails c = new CommunicationDetails();
        c.setCurrentAddressLine1(d.currentAddressLine1);
        c.setCurrentAddressLine2(d.currentAddressLine2);
        c.setCurrentCity(d.currentCity);
        c.setCurrentState(d.currentState);
        c.setCurrentPincode(d.currentPincode);
        c.setCurrentResidenceOwnership(d.currentResidenceOwnership);
        c.setLivingDurationYears(d.livingDurationYears);
        c.setPermanentAddressLine1(d.permanentAddressLine1);
        c.setPermanentAddressLine2(d.permanentAddressLine2);
        c.setPermanentCity(d.permanentCity);
        c.setPermanentState(d.permanentState);
        c.setPermanentPincode(d.permanentPincode);
        c.setMobileNo(d.mobileNo);
        c.setLandlineNo(d.landlineNo);
        c.setEmailId(d.emailId);
        return c;
    }

    private EmploymentDetails mapEmployment(CustomerRequest.EmploymentDetailsDto d) {
        EmploymentDetails e = new EmploymentDetails();
        e.setOccupation(d.occupation);
        e.setCompanyName(d.companyName);
        e.setCompanyAddress(d.companyAddress);
        e.setDesignation(d.designation);
        e.setDepartment(d.department);
        e.setEmployeeNo(d.employeeNo);
        e.setOfficePhoneNo(d.officePhoneNo);
        e.setExt(d.ext);
        e.setFax(d.fax);
        e.setYearsInCurrentCompany(d.yearsInCurrentCompany);
        e.setPreviousEmploymentHistory(d.previousEmploymentHistory);
        e.setTotalLengthOfService(d.totalLengthOfService);
        return e;
    }

    private IncomeExpenseDetails mapIncomeExpense(CustomerRequest.IncomeExpenseDetailsDto d) {
        IncomeExpenseDetails i = new IncomeExpenseDetails();
        i.setMonthlyIncome(d.monthlyIncome);
        i.setOtherIncome(d.otherIncome != null ? d.otherIncome : BigDecimal.ZERO);
        i.setMonthlyExpenses(d.monthlyExpenses);
        i.setSavings(d.savings);
        i.setEmiPayment(d.emiPayment != null ? d.emiPayment : BigDecimal.ZERO);
        i.setStabilityOfIncome(d.stabilityOfIncome);
        return i;
    }
}
