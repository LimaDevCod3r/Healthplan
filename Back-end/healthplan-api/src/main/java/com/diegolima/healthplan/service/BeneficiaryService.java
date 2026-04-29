package com.diegolima.healthplan.service;

import com.diegolima.healthplan.dto.input.BeneficiaryCreateInput;
import com.diegolima.healthplan.dto.output.BeneficiaryOutput;
import com.diegolima.healthplan.mapper.BeneficiaryMapper;
import com.diegolima.healthplan.repository.BeneficiaryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BeneficiaryService {

    private final BeneficiaryRepository beneficiaryRepository;
    private final BeneficiaryMapper beneficiaryMapper;


    public BeneficiaryOutput create(BeneficiaryCreateInput beneficiaryCreateInput) {

        var beneficiary = beneficiaryRepository.findByCpf(beneficiaryCreateInput.cpf());

        if (beneficiary.isPresent()) {
            throw new RuntimeException("CPF is already registered in the system.");
        }

        var entity = beneficiaryMapper.toEntity(
                beneficiaryCreateInput
        );

        return beneficiaryMapper.toResponse(beneficiaryRepository.save(entity));

    }

}
