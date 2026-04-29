package com.diegolima.healthplan.entity.enums;

public enum BeneficiaryStatus {
    ACTIVE,
    INACTIVE,
    SUSPENDED;

    public static BeneficiaryStatus fromString(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Status is required.");
        }

        try {
            return BeneficiaryStatus.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException(
                    "Invalid status. Allowed values are: ACTIVE, INACTIVE, SUSPENDED."
            );
        }
    }
}