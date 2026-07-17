package com.bank.los.controller;



import com.bank.los.dto.CoApplicantDTO;
import com.bank.los.service.CoApplicantService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/co-applicants")
public class CoApplicantController {

    private final CoApplicantService service;

    public CoApplicantController(CoApplicantService service) {
        this.service = service;
    }

    // GET /api/co-applicants               -> all
    // GET /api/co-applicants?customerId=1   -> filtered by loan customer
    @GetMapping
    public ResponseEntity<List<CoApplicantDTO>> list(
            @RequestParam(required = false) Long customerId) {
        List<CoApplicantDTO> result = customerId != null
                ? service.getByCustomerId(customerId)
                : service.getAll();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CoApplicantDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<CoApplicantDTO> create(@Valid @RequestBody CoApplicantDTO dto) {
        CoApplicantDTO created = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CoApplicantDTO> update(@PathVariable Long id,
                                                  @Valid @RequestBody CoApplicantDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
