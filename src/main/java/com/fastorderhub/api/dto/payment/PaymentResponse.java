package com.fastorderhub.api.dto.payment;

public record PaymentResponse(
        Long pagamentoId,
        Long pedidoId,
        String status,
        String gatewayReference,
        String mensagem
) {}
