package com.fastorderhub.api.dto.order;

import java.math.BigDecimal;

public record OrderItemResponse(Long produtoId, String produtoNome, Integer quantidade, BigDecimal precoUnitario, BigDecimal subtotal) {}
