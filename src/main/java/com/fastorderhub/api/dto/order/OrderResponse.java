package com.fastorderhub.api.dto.order;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderResponse(
        Long pedidoId,
        Long unidadeId,
        Long clienteId,
        String canalPedido,
        String status,
        String formaPagamento,
        BigDecimal total,
        List<OrderItemResponse> itens,
        LocalDateTime createdAt
) {}
