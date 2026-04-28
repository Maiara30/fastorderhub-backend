package com.fastorderhub.api.dto.payment;

import jakarta.validation.constraints.NotBlank;

public record PaymentRequest(@NotBlank(message = "forma de simulação é obrigatória") String simulacao) {}
