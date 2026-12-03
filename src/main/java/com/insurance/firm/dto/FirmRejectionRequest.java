package com.insurance.firm.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record FirmRejectionRequest(
        @NotBlank(message = "Rejection reason is required")
        @Size(max = 1000, message = "Maximum 1000 characters")
        String reason
) {
}