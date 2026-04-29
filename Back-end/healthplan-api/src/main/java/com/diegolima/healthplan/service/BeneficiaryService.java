package com.diegolima.healthplan.service;

import com.diegolima.healthplan.entity.Beneficiary;
import com.diegolima.healthplan.repository.BeneficiaryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BeneficiaryService {

    private final BeneficiaryRepository beneficiaryRepository;


    public Beneficiary create(Beneficiary beneficiary) {

        var beneficiaryEntity = beneficiaryRepository.findByCpf(beneficiary.getCpf());

        if (beneficiaryEntity.isPresent()) {
            throw new RuntimeException("CPF is already registered in the system.");
        }

        return beneficiaryRepository.save(beneficiary);
    }

}
