package com.insurance.firm.service;

import com.insurance.firm.dto.BrokerFirmResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface BrokerApprovalService {
    public Page<BrokerFirmResponse> getPendingFirms(Pageable pageable);
    public BrokerFirmResponse approve(UUID firmId, String brokerId);
    public BrokerFirmResponse reject(UUID firmId, String brokerId, String reason);
}
