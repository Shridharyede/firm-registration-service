package com.insurance.firm.repository;

import com.insurance.firm.entity.FirmApprovalHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FirmApprovalHistoryRepository extends JpaRepository<FirmApprovalHistory,Long> {
}
