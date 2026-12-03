package com.insurance.firm.service;

import com.insurance.firm.dto.FirmRegistrationRequest;
import com.insurance.firm.dto.FirmResponse;

import java.net.InterfaceAddress;
import java.time.Instant;

public interface Firmservice {

    public FirmResponse registerFirm(FirmRegistrationRequest request);
    public String approve(String brokerId, long code, Instant now);
}
