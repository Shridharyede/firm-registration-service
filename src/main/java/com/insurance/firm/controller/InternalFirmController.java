
package com.insurance.firm.controller;

import com.insurance.firm.entity.Firm;
import com.insurance.firm.repository.FirmRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.UUID;

@RestController
@RequestMapping("/internal/firms")
public class InternalFirmController {
    private final FirmRepository firmRepository;
    private final byte[] expectedKey;

    public InternalFirmController(
            FirmRepository firmRepository,
            @Value("${internal.service-api-key}") String serviceKey
    ) {
        this.firmRepository = firmRepository;
        this.expectedKey = serviceKey.getBytes(StandardCharsets.UTF_8);
    }

    @GetMapping("/{id}/approval-status")
    public ApprovalStatus getApprovalStatus(
            @PathVariable UUID id,
            @RequestHeader(
                    value = "X-Internal-Service-Key",
                    required = false
            ) String suppliedKey
    ) {
        if (suppliedKey == null || !MessageDigest.isEqual(
                expectedKey,
                suppliedKey.getBytes(StandardCharsets.UTF_8))) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Invalid service credentials");
        }

        Firm firm = firmRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Firm not found"));

        return new ApprovalStatus(firm.getId(), firm.getStatus().name());
    }

    public record ApprovalStatus(UUID id, String status) {}
}
