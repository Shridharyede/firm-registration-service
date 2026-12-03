package com.insurance.firm.repository;

import com.insurance.firm.entity.Firm;
import com.insurance.firm.entity.FirmStatus;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface FirmRepository extends JpaRepository<Firm, UUID> {

    boolean existsByLoginEmail(String loginEmail);
    Page<Firm> findByStatus(
            FirmStatus status,
            Pageable pageable);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT f FROM Firm f WHERE f.id = :id")
    Optional<Firm> findByIdForUpdate(@Param("id") UUID uuid);
}
