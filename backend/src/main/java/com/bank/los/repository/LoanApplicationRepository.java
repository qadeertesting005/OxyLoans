package com.bank.los.repository;
import com.bank.los.entity.LoanApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface LoanApplicationRepository extends JpaRepository<LoanApplication, Long> {
    List<LoanApplication> findByCustomerCustomerIdOrderByCreatedAtDesc(Long customerId);
    boolean existsByCustomerCustomerIdAndLoanProductCodeAndStatus(Long customerId, String loanProductCode, String status);
}
