package com.fastorderhub.domain.entity;

import com.fastorderhub.domain.enums.PaymentStatus;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "payments")
public class Payment extends BaseEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false) @JoinColumn(name = "order_id", unique = true)
    private Order order;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal valor;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PaymentStatus status;

    @Column(name = "gateway_reference", length = 100)
    private String gatewayReference;

    @Column(name = "payload_request", columnDefinition = "TEXT")
    private String payloadRequest;

    @Column(name = "payload_response", columnDefinition = "TEXT")
    private String payloadResponse;

    public Long getId() { return id; }
    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }
    public PaymentStatus getStatus() { return status; }
    public void setStatus(PaymentStatus status) { this.status = status; }
    public String getGatewayReference() { return gatewayReference; }
    public void setGatewayReference(String gatewayReference) { this.gatewayReference = gatewayReference; }
    public String getPayloadRequest() { return payloadRequest; }
    public void setPayloadRequest(String payloadRequest) { this.payloadRequest = payloadRequest; }
    public String getPayloadResponse() { return payloadResponse; }
    public void setPayloadResponse(String payloadResponse) { this.payloadResponse = payloadResponse; }
}
