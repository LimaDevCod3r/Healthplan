package com.diegolima.healthplan.dto.input;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record BeneficiaryCreateInput(
        @NotBlank(message = "Name is required")
        @Size(min = 3, max = 150, message = "Name must be between 3 and 150 characters long.")
        String name,

        @NotBlank(message = "CPF is required")
        @Size(min = 11, max = 11, message = "CPF must contain exactly 11 digits.")
        String cpf,

        @NotNull(message = "Date of birth is required")
        @Past(message = "birthdate cannot be in the future.")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
        LocalDate dateOfBirth
) {
}
