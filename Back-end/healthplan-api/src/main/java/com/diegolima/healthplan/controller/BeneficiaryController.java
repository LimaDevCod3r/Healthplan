package com.diegolima.healthplan.controller;

import com.diegolima.healthplan.dto.input.BeneficiaryCreateInput;
import com.diegolima.healthplan.dto.input.BeneficiaryInput;
import com.diegolima.healthplan.dto.input.BeneficiaryStatusInput;
import com.diegolima.healthplan.dto.output.BeneficiaryOutput;
import com.diegolima.healthplan.dto.output.PaginatedOutput;
import com.diegolima.healthplan.service.BeneficiaryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api/beneficiaries")
@RequiredArgsConstructor
public class BeneficiaryController {

    private final BeneficiaryService beneficiaryService;

    @GetMapping
    public ResponseEntity<PaginatedOutput<BeneficiaryOutput>> update(Pageable pageable) {
        return ResponseEntity.ok().body(beneficiaryService.findAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BeneficiaryOutput> findById(@PathVariable Long id) {
        return ResponseEntity.ok().body(beneficiaryService.findById(id));
    }


    @PostMapping
    public ResponseEntity<BeneficiaryOutput> create(@Valid @RequestBody BeneficiaryCreateInput beneficiary) {
        return ResponseEntity.status(HttpStatus.CREATED).body(beneficiaryService.create(beneficiary));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Long id, @Valid @RequestBody BeneficiaryInput beneficiary) {
        beneficiaryService.updateById(id, beneficiary);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        beneficiaryService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Void> updateStatus(@PathVariable Long id, @Valid @RequestBody BeneficiaryStatusInput input) {
        beneficiaryService.updateStatus(id, input);
        return ResponseEntity.noContent().build();
    }
}
