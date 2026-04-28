package com.fastorderhub.application.service;

import com.fastorderhub.api.dto.payment.PaymentRequest;
import com.fastorderhub.api.dto.payment.PaymentResponse;
import com.fastorderhub.api.exception.ApiException;
import com.fastorderhub.domain.entity.Payment;
import com.fastorderhub.domain.enums.OrderStatus;
import com.fastorderhub.domain.enums.PaymentStatus;
import com.fastorderhub.domain.repository.PaymentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;
import java.util.UUID;

@Service
public class PaymentService {

    private final OrderService orderService;
    private final PaymentRepository paymentRepository;
    private final LoyaltyService loyaltyService;
    private final AuditService auditService;

    public PaymentService(OrderService orderService,
                          PaymentRepository paymentRepository,
                          LoyaltyService loyaltyService,
                          AuditService auditService) {
        this.orderService = orderService;
        this.paymentRepository = paymentRepository;
        this.loyaltyService = loyaltyService;
        this.auditService = auditService;
    }

    @Transactional
    public PaymentResponse processMockPayment(Long orderId, PaymentRequest request) {
        var order = orderService.getEntityById(orderId);

        if (order.getStatus() != OrderStatus.AGUARDANDO_PAGAMENTO) {
            throw new ApiException(
                    HttpStatus.CONFLICT,
                    "PAGAMENTO_NAO_PERMITIDO",
                    "O pedido não está aguardando pagamento."
            );
        }

        String simulacao = request.simulacao().trim().toUpperCase(Locale.ROOT);

        boolean approved;
        if ("APROVADO".equals(simulacao)) {
            approved = true;
        } else if ("RECUSADO".equals(simulacao)) {
            approved = false;
        } else {
            throw new ApiException(
                    HttpStatus.UNPROCESSABLE_ENTITY,
                    "SIMULACAO_INVALIDA",
                    "A simulação deve ser APROVADO ou RECUSADO."
            );
        }

        Payment payment = paymentRepository.findByOrderId(orderId).orElseGet(Payment::new);
        payment.setOrder(order);
        payment.setValor(order.getTotal());
        payment.setGatewayReference("MOCK-" + UUID.randomUUID());
        payment.setPayloadRequest("{\"simulacao\": \"" + simulacao + "\"}");
        payment.setStatus(approved ? com.fastorderhub.domain.enums.PaymentStatus.APROVADO
                                   : com.fastorderhub.domain.enums.PaymentStatus.RECUSADO);
        payment.setPayloadResponse("{\"gateway\": \"MOCK\", \"resultado\": \"" + payment.getStatus().name() + "\"}");
        paymentRepository.save(payment);

        if (approved) {
            order.setStatus(OrderStatus.PAGO);
            int pontos = order.getTotal().intValue();
            loyaltyService.creditarPontos(
                    order.getCustomer().getId(),
                    pontos,
                    "Crédito por pagamento do pedido " + order.getId()
            );
        } else {
            order.setStatus(OrderStatus.PAGAMENTO_RECUSADO);
        }

        auditService.registrar(
                "PROCESSAR_PAGAMENTO",
                "PAYMENT",
                payment.getId().toString(),
                "Pedido " + orderId + " -> " + payment.getStatus().name()
        );

        return new PaymentResponse(
                payment.getId(),
                order.getId(),
                payment.getStatus().name(),
                payment.getGatewayReference(),
                approved ? "Pagamento mock aprovado." : "Pagamento mock recusado."
        );
    }
}