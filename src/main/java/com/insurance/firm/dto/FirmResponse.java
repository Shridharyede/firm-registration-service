package com.insurance.firm.dto;

import com.insurance.firm.entity.FirmStatus;
import java.time.Instant;
import java.util.UUID;

public record FirmResponse(
        UUID id,
        String firmName,
        String loginEmail,
        String communicationEmail,
        String phone,
        String city,
        String state,
        String pin,
        String country,
        FirmStatus status,
        Instant createdAt
) {
}