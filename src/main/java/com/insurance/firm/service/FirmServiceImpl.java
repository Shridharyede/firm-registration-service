package com.insurance.firm.service;

import com.insurance.firm.dto.FirmRegistrationRequest;
import com.insurance.firm.dto.FirmResponse;
import com.insurance.firm.entity.Address;
import com.insurance.firm.entity.Firm;
import com.insurance.firm.entity.FirmStatus;
import com.insurance.firm.exception.DuplicateFirmException;
import com.insurance.firm.repository.FirmRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Locale;

@Service
public class FirmServiceImpl implements Firmservice{

    private final FirmRepository firmRepository;

    public FirmServiceImpl(FirmRepository firmRepository) {
        this.firmRepository = firmRepository;
    }

    @Override
    public FirmResponse registerFirm(FirmRegistrationRequest request) {
        String loginEmail = request.loginEmail()
                .trim()
                .toLowerCase(Locale.ROOT);

        if(firmRepository.existsByLoginEmail(loginEmail)){
            throw new DuplicateFirmException(
                    "A firm is already registred with this login email");
        }

        var addressRequest = request.address();
        Address address = new Address(
                addressRequest.city().trim(),
                addressRequest.state().trim(),
                addressRequest.pin().trim(),
                addressRequest.country().trim()
        );

        Firm firm = new Firm(
                request.firmName().trim(),
                loginEmail,
                normalizeOptionalEmail(request.communicationEmail()),
                request.phone(),
                FirmStatus.PENDING,
                address
        );

        try{
            Firm savedFirm = firmRepository.save(firm);
            return toResponse(savedFirm);
        }catch (DataIntegrityViolationException e){
            e.printStackTrace();
            throw new DuplicateFirmException(
                    "A firm with these registration details already exists"
            );
        }
    }

    @Override
    public String approve(String brokerId, long code, Instant now) {
        return "";
    }

    private String normalizeOptionalEmail(String email){
        if(email == null || email.isBlank()) return null;

        return email.trim().toLowerCase(Locale.ROOT);
    }
    private FirmResponse toResponse(Firm firm){

        Address address = firm.getAddress();
        return new FirmResponse(
                firm.getId(),
                firm.getFirmName(),
                firm.getLoginEmail(),
                firm.getCommunicationEmail(),
                firm.getPhone(),
                address.getCity(),
                address.getState(),
                address.getPin(),
                address.getCountry(),
                firm.getStatus(),
                firm.getCreatedAt()
        );
    }
}
