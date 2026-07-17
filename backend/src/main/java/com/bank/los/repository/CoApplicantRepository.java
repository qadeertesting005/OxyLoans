package com.bank.los.repository;

import com.bank.los.dto.CoApplicantDTO;
import com.bank.los.entity.CoApplicant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CoApplicantRepository extends JpaRepository<CoApplicant,Long> {

    List<CoApplicant>findByCustomerId(Long customerId);
}
