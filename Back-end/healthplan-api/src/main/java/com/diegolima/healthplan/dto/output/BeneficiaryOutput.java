package com.diegolima.healthplan.dto.output;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;

import java.time.LocalDate;

@Builder
public record BeneficiaryOutput(
        Long id,
        String name,
        String cpf,
        @JsonFormat(shape = JsonFormat.Shape.STRING,pattern = "dd/MM/yyyy")
        LocalDate dateOfBirth,
        String status
) {
}
