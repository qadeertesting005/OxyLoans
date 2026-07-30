package com.bank.los.controller;
import com.bank.los.dto.*; import com.bank.los.service.LoanApplicationService; import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api") @CrossOrigin(origins = "*")
public class LoanApplicationController {
 private final LoanApplicationService service; public LoanApplicationController(LoanApplicationService service) { this.service=service; }
 @GetMapping("/loan-products") public List<LoanProductResponse> products() { return service.getProducts(); }
 @PostMapping("/loan-applications") public ResponseEntity<LoanApplicationResponse> create(@Valid @RequestBody LoanApplicationRequest request) { return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request)); }
 @GetMapping("/loan-applications/{id}") public LoanApplicationResponse get(@PathVariable Long id) { return service.get(id); }
 @PutMapping("/loan-applications/{id}") public LoanApplicationResponse update(@PathVariable Long id, @Valid @RequestBody LoanApplicationRequest request) { return service.update(id, request); }
 @GetMapping("/customers/{customerId}/loan-applications") public List<LoanApplicationResponse> byCustomer(@PathVariable Long customerId) { return service.getByCustomer(customerId); }
}
