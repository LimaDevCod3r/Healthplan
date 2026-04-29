package com.diegolima.healthplan.controller;

import com.diegolima.healthplan.dto.input.BeneficiaryCreateInput;
import com.diegolima.healthplan.dto.output.BeneficiaryOutput;
import com.diegolima.healthplan.service.BeneficiaryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/beneficiaries")
@RequiredArgsConstructor
public class BeneficiaryController {

    private final BeneficiaryService beneficiaryService;

    @GetMapping
    public ResponseEntity<List<BeneficiaryOutput>> findAll() {
        return ResponseEntity.ok().body(beneficiaryService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BeneficiaryOutput> findById(@PathVariable Long id) {
        return ResponseEntity.ok().body(beneficiaryService.findById(id));
    }


    @PostMapping
    public ResponseEntity<BeneficiaryOutput> create(@Valid @RequestBody BeneficiaryCreateInput beneficiary) {
        return ResponseEntity.status(HttpStatus.CREATED).body(beneficiaryService.create(beneficiary));
    }
}
