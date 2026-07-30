package com.bank.los.service;

import com.bank.los.dto.*;
import com.bank.los.entity.Customer;
import com.bank.los.entity.LoanApplication;
import com.bank.los.exception.ResourceNotFoundException;
import com.bank.los.mapper.LoanApplicationMapper;
import com.bank.los.repository.CustomerRepository;
import com.bank.los.repository.LoanApplicationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class LoanApplicationServiceImpl implements LoanApplicationService {
    private static final List<LoanProductResponse> PRODUCTS = List.of(
            new LoanProductResponse("HOME_LOAN", "Home Loan", new BigDecimal("8.50"), new BigDecimal("20.00"), 360),
            new LoanProductResponse("VEHICLE_LOAN", "Vehicle Loan", new BigDecimal("9.25"), new BigDecimal("15.00"), 84),
            new LoanProductResponse("EDUCATION_LOAN", "Education Loan", new BigDecimal("8.75"), new BigDecimal("10.00"), 180),
            new LoanProductResponse("PERSONAL_LOAN", "Personal Loan", new BigDecimal("12.00"), BigDecimal.ZERO, 60),
            new LoanProductResponse("BUSINESS_LOAN", "Business Loan", new BigDecimal("11.00"), new BigDecimal("25.00"), 120));
    private final LoanApplicationRepository repository; private final CustomerRepository customerRepository; private final LoanApplicationMapper mapper;
    public LoanApplicationServiceImpl(LoanApplicationRepository repository, CustomerRepository customerRepository, LoanApplicationMapper mapper) { this.repository=repository; this.customerRepository=customerRepository; this.mapper=mapper; }
    @Override public LoanApplicationResponse create(LoanApplicationRequest request) {
        validateBusinessRules(request); Product product = productFor(request.loanProductCode);
        if (repository.existsByCustomerCustomerIdAndLoanProductCodeAndStatus(request.customerId, product.code(), "ACTIVE")) throw new IllegalArgumentException("An active application already exists for this customer and loan product");
        Customer customer = customerRepository.findById(request.customerId).orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + request.customerId));
        LoanApplication entity = new LoanApplication(); entity.setCustomer(customer); entity.setLoanProductCode(product.code()); entity.setLoanProductName(product.name()); apply(request, entity); entity.setCreatedBy(request.performedBy.trim());
        return mapper.toResponse(repository.save(entity));
    }
    @Override @Transactional(readOnly=true) public LoanApplicationResponse get(Long id) { return mapper.toResponse(find(id)); }
    @Override public LoanApplicationResponse update(Long id, LoanApplicationRequest request) {
        validateBusinessRules(request); LoanApplication entity=find(id); Product product=productFor(request.loanProductCode);
        if (!entity.getCustomer().getCustomerId().equals(request.customerId)) throw new IllegalArgumentException("Customer ID cannot be changed for an existing application");
        if (!entity.getLoanProductCode().equals(product.code()) && repository.existsByCustomerCustomerIdAndLoanProductCodeAndStatus(request.customerId, product.code(), "ACTIVE")) throw new IllegalArgumentException("An active application already exists for this customer and loan product");
        entity.setLoanProductCode(product.code()); entity.setLoanProductName(product.name()); apply(request, entity); entity.setUpdatedBy(request.performedBy.trim()); return mapper.toResponse(repository.save(entity));
    }
    @Override @Transactional(readOnly=true) public List<LoanApplicationResponse> getByCustomer(Long customerId) { if (!customerRepository.existsById(customerId)) throw new ResourceNotFoundException("Customer not found: " + customerId); return repository.findByCustomerCustomerIdOrderByCreatedAtDesc(customerId).stream().map(mapper::toResponse).toList(); }
    @Override @Transactional(readOnly=true) public List<LoanProductResponse> getProducts() { return PRODUCTS.stream().map(p -> new LoanProductResponse(p.code(),p.name(),p.defaultInterestRate(),p.marginRequiredPercent(),p.maximumLoanPeriodMonths())).toList(); }
    private LoanApplication find(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Loan application not found: " + id)); }
    private Product productFor(String code) { return PRODUCTS.stream().filter(p -> p.code().equals(code)).findFirst().map(p -> new Product(p.code(),p.name(),p.defaultInterestRate(),p.marginRequiredPercent(),p.maximumLoanPeriodMonths())).orElseThrow(() -> new IllegalArgumentException("Unknown loan product")); }
    private void validateBusinessRules(LoanApplicationRequest r) { if (r.projectCost.compareTo(r.loanAmountRequested) < 0) throw new IllegalArgumentException("Project cost must be greater than or equal to the loan amount"); if (r.initialHolidayPeriodMonths >= r.loanPeriodMonths) throw new IllegalArgumentException("Holiday period must be less than the loan period"); }
    private void apply(LoanApplicationRequest r, LoanApplication e) { e.setLoanAmountRequested(r.loanAmountRequested); e.setProjectCost(r.projectCost); e.setInterestType(r.interestType); e.setInterestRate(r.interestRate); e.setInitialHolidayPeriodMonths(r.initialHolidayPeriodMonths); e.setLoanPeriodMonths(r.loanPeriodMonths); e.setInstallmentPeriodicity(r.installmentPeriodicity); e.setMarginRequiredPercent(r.marginRequiredPercent); e.setMarginOfferedPercent(r.marginOfferedPercent); e.setLoanPurpose(r.loanPurpose.trim()); e.setLoanDescription(r.loanDescription.trim()); }
    private record Product(String code, String name, BigDecimal rate, BigDecimal margin, Integer maxMonths) {}
}
