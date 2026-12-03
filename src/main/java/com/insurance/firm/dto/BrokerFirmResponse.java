package com.insurance.firm.dto;

import com.insurance.firm.entity.FirmStatus;
import java.time.Instant;
import java.util.UUID;

public record BrokerFirmResponse(
        UUID id,
        Long firmCode,
        String firmName,
        String loginEmail,
        String phone,
        FirmStatus status,
        String approvedBy,
        String rejectionReason,
        Instant createdAt,
        Instant decisionAt
) {
}