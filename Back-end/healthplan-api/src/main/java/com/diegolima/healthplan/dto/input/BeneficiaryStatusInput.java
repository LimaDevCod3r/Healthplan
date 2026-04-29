package com.diegolima.healthplan.dto.input;

import jakarta.validation.constraints.NotBlank;

public record BeneficiaryStatusInput(
        @NotBlank(message = "Status is required")
        String status
) {
}