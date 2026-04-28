package com.fastorderhub.api.controller;

import com.fastorderhub.api.dto.payment.PaymentRequest;
import com.fastorderhub.api.dto.payment.PaymentResponse;
import com.fastorderhub.application.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pagamentos")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/pedido/{pedidoId}/mock")
    @PreAuthorize("hasAnyRole('CLIENTE','ATENDENTE','ADMIN','GERENTE')")
    public PaymentResponse pay(@PathVariable("pedidoId") Long pedidoId,
                               @Valid @RequestBody PaymentRequest request) {
        return paymentService.processMockPayment(pedidoId, request);
    }
}