package com.insurance.firm.service;

import com.insurance.firm.dto.BrokerFirmResponse;
import com.insurance.firm.entity.Firm;
import com.insurance.firm.entity.FirmApprovalHistory;
import com.insurance.firm.entity.FirmStatus;
import com.insurance.firm.repository.FirmApprovalHistoryRepository;
import com.insurance.firm.repository.FirmRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.UUID;

@Service
public class BrokerApprovalServiceImpl implements BrokerApprovalService {

    private final FirmRepository firmRepository;
    private final FirmApprovalHistoryRepository historyRepository;
    private final JdbcTemplate jdbcTemplate;

    public BrokerApprovalServiceImpl(
            FirmRepository firmRepository,
            FirmApprovalHistoryRepository historyRepository,
            JdbcTemplate jdbcTemplate) {
        this.firmRepository = firmRepository;
        this.historyRepository = historyRepository;
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Page<BrokerFirmResponse> getPendingFirms(Pageable pageable) {
        return firmRepository.findByStatus(
                FirmStatus.PENDING,pageable
        ).map(this:: toResponse);
    }

    @Transactional
    public BrokerFirmResponse approve(UUID firmId, String brokerId){
        Firm firm = getFirmForUpdate(firmId);
        ensurePending(firm);

        Long firmCode =jdbcTemplate.queryForObject(
                "select nextval('firm_code_seq')",
                Long.class
        );
        Instant now = Instant.now();
        firm.approve(brokerId,firmCode,now);
        Firm saved = firmRepository.saveAndFlush(firm);

        historyRepository.save(new FirmApprovalHistory(
                saved.getId(),
                FirmStatus.APPROVED,
                brokerId,
                null,
                now));

        return toResponse(saved);
    }
    @Transactional
    public BrokerFirmResponse reject(
            UUID firmId, String brokerId, String reason) {

        if (reason == null || reason.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Rejection reason is required");
        }

        String normalizedReason = reason.trim();

        if (normalizedReason.length() > 1000) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Rejection reason cannot exceed 1000 characters");
        }

        Firm firm = getFirmForUpdate(firmId);
        ensurePending(firm);

        Instant now = Instant.now();

        firm.reject(brokerId, normalizedReason, now);
        Firm saved = firmRepository.saveAndFlush(firm);

        historyRepository.save(new FirmApprovalHistory(
                saved.getId(),
                FirmStatus.REJECTED,
                brokerId,
                normalizedReason,
                now));

        return toResponse(saved);
    }

    private Firm getFirmForUpdate(UUID firmId){
        return firmRepository.findByIdForUpdate(firmId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Firm not Found"
                ));
    }
    private void ensurePending(Firm firm){
        if(firm.getStatus() != FirmStatus.PENDING){
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Firm has been already processed"
            );
        }
    }











    private BrokerFirmResponse toResponse(Firm firm) {
        return new BrokerFirmResponse(
                firm.getId(),
                firm.getFirmCode(),
                firm.getFirmName(),
                firm.getLoginEmail(),
                firm.getPhone(),
                firm.getStatus(),
                firm.getApprovedBy(),
                firm.getRejectionReason(),
                firm.getCreatedAt(),
                firm.getDecisionAt());
    }
}
