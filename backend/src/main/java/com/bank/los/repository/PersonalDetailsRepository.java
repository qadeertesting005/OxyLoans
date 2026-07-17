package com.bank.los.repository;

import com.bank.los.entity.PersonalDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonalDetailsRepository extends JpaRepository <PersonalDetails,Long> {
}
