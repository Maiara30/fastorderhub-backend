package com.fastorderhub.api.dto.product;

import java.math.BigDecimal;

public record MenuItemResponse(
        Long produtoId,
        String nome,
        String descricao,
        BigDecimal preco,
        boolean disponivel
) {}
