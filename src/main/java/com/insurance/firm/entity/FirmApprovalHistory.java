package com.insurance.firm.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "firm_approval_history")
public class FirmApprovalHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "firm_id", nullable = false)
    private UUID firmId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private FirmStatus decision;

    @Column(name = "broker_id", nullable = false, length = 150)
    private String brokerId;

    @Column(length = 1000)
    private String reason;

    @Column(name = "decided_at", nullable = false)
    private Instant decidedAt;

    protected FirmApprovalHistory() {
    }

    public FirmApprovalHistory(
            UUID firmId,
            FirmStatus decision,
            String brokerId,
            String reason,
            Instant decidedAt) {
        this.firmId = firmId;
        this.decision = decision;
        this.brokerId = brokerId;
        this.reason = reason;
        this.decidedAt = decidedAt;
    }
}