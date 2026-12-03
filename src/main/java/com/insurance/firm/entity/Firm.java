package com.insurance.firm.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.hibernate.annotations.UuidGenerator;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "firms")
public class Firm {
    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;
    @Column(name = "firm_name", nullable =false, length = 200)
    private String firmName;
    @Column(name ="login_email",nullable = false,length = 254)
    @Email
    private String loginEmail;
    @Column(length = 245)
    @Email
    private String communicationEmail;
    @Column(nullable = false, length = 20)
    private String phone;
    @Embedded
    private Address address;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    private FirmStatus status;
    @Column(length = 1000)
    private String rejectionReason;
    @Column(length = 1000)
    private String documnetPath;
    private Instant createdAt;
    private Instant updatedAt;
    private String createdBy;
    private String updatedBy;
    @Column(name = "firm_code", unique = true)

    private Long firmCode;
    @Column(name = "approved_by", length = 150)
    private String approvedBy;
    @Column(name = "decision_at")
    private Instant decisionAt;

    public Firm() {
    }

    public Firm(UUID id, String firmName, String loginEmail, String communicationEmail, String phone, Address address, FirmStatus status, String rejectionReason, String documnetPath, Instant createdAt, Instant updatedAt, String createdBy, String updatedBy, Long firmCode, String approvedBy, Instant decisionAt) {
        this.id = id;
        this.firmName = firmName;
        this.loginEmail = loginEmail;
        this.communicationEmail = communicationEmail;
        this.phone = phone;
        this.address = address;
        this.status = status;
        this.rejectionReason = rejectionReason;
        this.documnetPath = documnetPath;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.createdBy = createdBy;
        this.updatedBy = updatedBy;
        this.firmCode = firmCode;
        this.approvedBy = approvedBy;
        this.decisionAt = decisionAt;
    }

    public Firm(String firmName, String loginEmail, String communicationEmail, String phone, FirmStatus status, Address address) {
        this.firmName = firmName;
        this.loginEmail = loginEmail;
        this.communicationEmail = communicationEmail;
        this.phone = phone;
        this.status = status;
        this.address = address;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getFirmName() {
        return firmName;
    }

    public void setFirmName(String firmName) {
        this.firmName = firmName;
    }

    public String getLoginEmail() {
        return loginEmail;
    }

    public void setLoginEmail(String loginEmail) {
        this.loginEmail = loginEmail;
    }

    public String getCommunicationEmail() {
        return communicationEmail;
    }

    public void setCommunicationEmail(String communicationEmail) {
        this.communicationEmail = communicationEmail;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public FirmStatus getStatus() {
        return status;
    }

    public String getRejectionReason() {
        return rejectionReason;
    }

    public void setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }

    public String getDocumnetPath() {
        return documnetPath;
    }

    public void setDocumnetPath(String documnetPath) {
        this.documnetPath = documnetPath;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }
    public void approve(String brokerId, long code, Instant now) {
        if (this.status != FirmStatus.PENDING) {
            throw new IllegalStateException(
                    "Only pending firms can be approved");
        }

        this.status = FirmStatus.APPROVED;
        this.firmCode = code;
        this.approvedBy = brokerId;
        this.decisionAt = now;
        this.rejectionReason = null;
    }

    public void reject(String brokerId, String reason, Instant now) {
        if (this.status != FirmStatus.PENDING) {
            throw new IllegalStateException(
                    "Only pending firms can be rejected");
        }

        this.status = FirmStatus.REJECTED;
        this.approvedBy = brokerId;
        this.decisionAt = now;
        this.rejectionReason = reason;
    }

    public Long getFirmCode() {
        return firmCode;
    }

    public String getApprovedBy() {
        return approvedBy;
    }

    public Instant getDecisionAt() {
        return decisionAt;
    }
}
