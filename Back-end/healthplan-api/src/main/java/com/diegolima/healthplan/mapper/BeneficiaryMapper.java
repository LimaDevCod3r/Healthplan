package com.diegolima.healthplan.mapper;

import com.diegolima.healthplan.dto.input.BeneficiaryCreateInput;
import com.diegolima.healthplan.dto.input.BeneficiaryInput;
import com.diegolima.healthplan.dto.output.BeneficiaryOutput;
import com.diegolima.healthplan.entity.Beneficiary;
import com.diegolima.healthplan.entity.enums.BeneficiaryStatus;
import org.springframework.stereotype.Component;

@Component
public class BeneficiaryMapper {

    public Beneficiary toEntity(BeneficiaryCreateInput input) {
        if (input == null) {
            return null;
        }

        return Beneficiary.builder()
                .name(input.name())
                .cpf(input.cpf())
                .dateOfBirth(input.dateOfBirth())
                .status(BeneficiaryStatus.ACTIVE)
                .build();
    }

    public void updateEntity(Beneficiary beneficiary, BeneficiaryInput input) {
        beneficiary.setName(input.name());
        beneficiary.setCpf(input.cpf());
        beneficiary.setDateOfBirth(input.dateOfBirth());
        beneficiary.setStatus(BeneficiaryStatus.fromString(input.status()));
    }

    public BeneficiaryOutput toResponse(Beneficiary beneficiary) {
        if (beneficiary == null) {
            return null;
        }

        return BeneficiaryOutput.builder()
                .id(beneficiary.getId())
                .name(beneficiary.getName())
                .cpf(beneficiary.getCpf())
                .dateOfBirth(beneficiary.getDateOfBirth())
                .status(beneficiary.getStatus().name())
                .build();
    }
}