package com.bank.los.service;
import com.bank.los.dto.*; import java.util.List;
public interface LoanApplicationService { LoanApplicationResponse create(LoanApplicationRequest request); LoanApplicationResponse get(Long id); LoanApplicationResponse update(Long id, LoanApplicationRequest request); List<LoanApplicationResponse> getByCustomer(Long customerId); List<LoanProductResponse> getProducts(); }
