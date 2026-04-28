package com.fastorderhub.api.controller;

import com.fastorderhub.api.dto.loyalty.LoyaltyConsentRequest;
import com.fastorderhub.api.dto.loyalty.LoyaltyResponse;
import com.fastorderhub.application.service.LoyaltyService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/fidelidade")
public class LoyaltyController {

    private final LoyaltyService loyaltyService;

    public LoyaltyController(LoyaltyService loyaltyService) { this.loyaltyService = loyaltyService; }

    @PutMapping("/usuarios/{userId}/consentimento")
    @PreAuthorize("hasAnyRole('CLIENTE','ADMIN')")
    public LoyaltyResponse consent(@PathVariable Long userId, @Valid @RequestBody LoyaltyConsentRequest request) {
        return loyaltyService.upsertConsent(userId, request);
    }

    @GetMapping("/usuarios/{userId}")
    @PreAuthorize("hasAnyRole('CLIENTE','ADMIN','GERENTE')")
    public LoyaltyResponse get(@PathVariable Long userId) {
        return loyaltyService.getByUser(userId);
    }
}
