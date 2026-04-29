package com.diegolima.healthplan.controller;

import com.diegolima.healthplan.entity.Beneficiary;
import com.diegolima.healthplan.service.BeneficiaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api/beneficiaries")
@RequiredArgsConstructor
public class BeneficiaryController {

    private final BeneficiaryService beneficiaryService;

    @PostMapping
    public ResponseEntity<Beneficiary> create(@RequestBody Beneficiary beneficiary){
        return  ResponseEntity.status(HttpStatus.CREATED).body(beneficiaryService.create(beneficiary));
    }

}
