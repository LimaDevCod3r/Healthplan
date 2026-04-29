package com.diegolima.healthplan.mapper;

import com.diegolima.healthplan.dto.input.BeneficiaryCreateInput;
import com.diegolima.healthplan.dto.output.BeneficiaryOutput;
import com.diegolima.healthplan.entity.Beneficiary;
import com.diegolima.healthplan.entity.enums.BeneficiaryStatus;
import org.springframework.stereotype.Component;

@Component
public class BeneficiaryMapper {

    public Beneficiary toEntity(BeneficiaryCreateInput request) {

        if (request == null) {
            return null;
        }

        return Beneficiary.builder()
                .name(request.name())
                .cpf(request.cpf())
                .dateOfBirth(request.dateOfBirth())
                .status(BeneficiaryStatus.valueOf(request.status().toUpperCase()))
                .build();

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
                .status(String.valueOf(beneficiary.getStatus()).toUpperCase())
                .build();

    }
}
