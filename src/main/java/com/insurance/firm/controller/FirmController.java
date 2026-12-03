package com.insurance.firm.controller;

import com.insurance.firm.dto.FirmRegistrationRequest;
import com.insurance.firm.dto.FirmResponse;
import com.insurance.firm.service.Firmservice;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/firms")
public class FirmController {

    private final Firmservice firmservice;

    public FirmController(Firmservice firmservice) {
        this.firmservice = firmservice;
    }

    @PostMapping("/register")
    public ResponseEntity<FirmResponse> registerFirm(
            @Valid @RequestBody FirmRegistrationRequest request){

        FirmResponse response = firmservice.registerFirm(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);

    }
}
