package com.insurance.firm.controller;

import com.insurance.firm.dto.BrokerFirmResponse;
import com.insurance.firm.dto.FirmRejectionRequest;
import com.insurance.firm.service.BrokerApprovalService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/broker/firms")
public class BrokerApprovalController {

    private final BrokerApprovalService approvalService;

    public BrokerApprovalController(
            BrokerApprovalService approvalService) {
        this.approvalService = approvalService;
    }

    @GetMapping("/pending")
    public Page<BrokerFirmResponse> getPendingFirms(
            @PageableDefault(
                    size = 20,
                    sort = "createdAt",
                    direction = Sort.Direction.DESC)
            Pageable pageable) {

        return approvalService.getPendingFirms(pageable);
    }

    @PostMapping("/{firmId}/approve")
    public ResponseEntity<BrokerFirmResponse> approve(
            @PathVariable UUID firmId,
            @RequestHeader("X-Broker-Id") String brokerId) {

        return ResponseEntity.ok(
                approvalService.approve(firmId, validateBrokerId(brokerId)));
    }

    @PostMapping("/{firmId}/reject")
    public ResponseEntity<BrokerFirmResponse> reject(
            @PathVariable UUID firmId,
            @RequestHeader("X-Broker-Id") String brokerId,
            @Valid @RequestBody FirmRejectionRequest request) {

        return ResponseEntity.ok(
                approvalService.reject(
                        firmId,
                        validateBrokerId(brokerId),
                        request.reason()));
    }

    private String validateBrokerId(String brokerId) {
        if (brokerId == null || brokerId.isBlank()
                || brokerId.length() > 150) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.BAD_REQUEST,
                    "Invalid broker identity");
        }

        return brokerId.trim();
    }
}