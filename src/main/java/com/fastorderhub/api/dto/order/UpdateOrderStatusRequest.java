package com.fastorderhub.api.dto.order;

import com.fastorderhub.domain.enums.OrderStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateOrderStatusRequest(@NotNull(message = "status é obrigatório") OrderStatus status) {}
