package com.fastorderhub.api.dto.inventory;

public record InventoryResponse(Long produtoId, String produtoNome, Integer quantidadeDisponivel) {}
