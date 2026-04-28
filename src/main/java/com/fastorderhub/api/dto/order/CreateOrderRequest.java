package com.fastorderhub.api.dto.order;

import com.fastorderhub.domain.enums.OrderChannel;
import com.fastorderhub.domain.enums.PaymentMethod;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record CreateOrderRequest(
        @NotNull(message = "unidadeId é obrigatório") Long unidadeId,
        @NotNull(message = "canalPedido é obrigatório") OrderChannel canalPedido,
        @NotEmpty(message = "É necessário informar ao menos um item") List<@Valid OrderItemRequest> itens,
        @NotNull(message = "formaPagamento é obrigatória") PaymentMethod formaPagamento
) {}
