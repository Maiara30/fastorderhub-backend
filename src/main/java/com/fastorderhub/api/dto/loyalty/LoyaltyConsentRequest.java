package com.fastorderhub.api.dto.loyalty;

import com.fastorderhub.domain.enums.LoyaltyConsentStatus;
import jakarta.validation.constraints.NotNull;

public record LoyaltyConsentRequest(@NotNull(message = "consentimento é obrigatório") LoyaltyConsentStatus consentimento) {}
