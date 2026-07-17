package com.bank.los.service;


import com.bank.los.dto.CoApplicantDTO;
import com.bank.los.entity.CoApplicant;
import com.bank.los.repository.CoApplicantRepository;
import com.bank.los.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CoApplicantService {

    private final CoApplicantRepository repository;

    public CoApplicantService(CoApplicantRepository repository) {
        this.repository = repository;
    }

    public List<CoApplicantDTO> getByCustomerId(Long customerId) {
        return repository.findByCustomerId(customerId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public List<CoApplicantDTO> getAll() {
        return repository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    public CoApplicantDTO getById(Long id) {
        return toDto(findEntity(id));
    }

    public CoApplicantDTO create(CoApplicantDTO dto) {
        CoApplicant entity = new CoApplicant();
        applyDtoToEntity(dto, entity);
        entity.setGeneratedCustomerId(generateCustomerId(entity.getApplicantType()));
        CoApplicant saved = repository.save(entity);
        return toDto(saved);
    }

    public CoApplicantDTO update(Long id, CoApplicantDTO dto) {
        CoApplicant entity = findEntity(id);
        applyDtoToEntity(dto, entity);
        return toDto(repository.save(entity));
    }

    public void delete(Long id) {
        CoApplicant entity = findEntity(id);
        repository.delete(entity);
    }

    private CoApplicant findEntity(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Co-applicant not found with id: " + id));
    }

    private void applyDtoToEntity(CoApplicantDTO dto, CoApplicant entity) {
        entity.setCustomerId(dto.getCustomerId());
        entity.setApplicantType(dto.getApplicantType());

        entity.setFirstName(dto.getFirstName());
        entity.setMiddleName(dto.getMiddleName());
        entity.setLastName(dto.getLastName());
        entity.setFatherName(dto.getFatherName());
        entity.setDateOfBirth(dto.getDateOfBirth());
        entity.setAge(dto.getDateOfBirth() != null
                ? Period.between(dto.getDateOfBirth(), LocalDate.now()).getYears()
                : dto.getAge());
        entity.setGender(dto.getGender());
        entity.setMaritalStatus(dto.getMaritalStatus());
        entity.setNomineeName(dto.getNomineeName());
        entity.setNomineeRelation(dto.getNomineeRelation());

        entity.setPhoneNumber(dto.getPhoneNumber());
        entity.setMobileNumber(dto.getMobileNumber());
        entity.setEmailId(dto.getEmailId());
        entity.setResidenceAddress(dto.getResidenceAddress());
        entity.setOfficeAddress(dto.getOfficeAddress());
        entity.setPermanentAddress(dto.getPermanentAddress());
        entity.setDistrict(dto.getDistrict());
        entity.setState(dto.getState());

        entity.setEmploymentType(dto.getEmploymentType());
        entity.setCompanyName(dto.getCompanyName());
        entity.setDesignation(dto.getDesignation());
        entity.setEmploymentOfficeAddress(dto.getEmploymentOfficeAddress());
        entity.setExperienceYears(dto.getExperienceYears());
        entity.setExperienceMonths(dto.getExperienceMonths());

        entity.setMonthlyIncome(dto.getMonthlyIncome());
        entity.setMonthlyExpenses(dto.getMonthlyExpenses());
        entity.setEmiPayment(dto.getEmiPayment());
    }

    /** Mimics LOS behavior of auto-creating a Customer ID for each linked party. */
    private String generateCustomerId(CoApplicant.ApplicantType type) {
        String prefix = switch (type) {
            case CO_APPLICANT -> "COAP";
            case CO_OBLIGANT -> "COOB";
            case GUARANTOR -> "GRNT";
        };
        long sequence = repository.count() + 1;
        return prefix + "-" + String.format("%06d", sequence);
    }

    private CoApplicantDTO toDto(CoApplicant e) {
        CoApplicantDTO dto = new CoApplicantDTO();
        dto.setId(e.getId());
        dto.setCustomerId(e.getCustomerId());
        dto.setApplicantType(e.getApplicantType());
        dto.setGeneratedCustomerId(e.getGeneratedCustomerId());

        dto.setFirstName(e.getFirstName());
        dto.setMiddleName(e.getMiddleName());
        dto.setLastName(e.getLastName());
        dto.setFatherName(e.getFatherName());
        dto.setDateOfBirth(e.getDateOfBirth());
        dto.setAge(e.getAge());
        dto.setGender(e.getGender());
        dto.setMaritalStatus(e.getMaritalStatus());
        dto.setNomineeName(e.getNomineeName());
        dto.setNomineeRelation(e.getNomineeRelation());

        dto.setPhoneNumber(e.getPhoneNumber());
        dto.setMobileNumber(e.getMobileNumber());
        dto.setEmailId(e.getEmailId());
        dto.setResidenceAddress(e.getResidenceAddress());
        dto.setOfficeAddress(e.getOfficeAddress());
        dto.setPermanentAddress(e.getPermanentAddress());
        dto.setDistrict(e.getDistrict());
        dto.setState(e.getState());

        dto.setEmploymentType(e.getEmploymentType());
        dto.setCompanyName(e.getCompanyName());
        dto.setDesignation(e.getDesignation());
        dto.setEmploymentOfficeAddress(e.getEmploymentOfficeAddress());
        dto.setExperienceYears(e.getExperienceYears());
        dto.setExperienceMonths(e.getExperienceMonths());

        dto.setMonthlyIncome(e.getMonthlyIncome());
        dto.setMonthlyExpenses(e.getMonthlyExpenses());
        dto.setEmiPayment(e.getEmiPayment());
        dto.setStatus(e.getStatus());
        return dto;
    }
}
