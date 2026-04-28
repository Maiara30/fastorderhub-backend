package com.fastorderhub.application.service;

import com.fastorderhub.api.dto.inventory.InventoryResponse;
import com.fastorderhub.api.exception.ApiException;
import com.fastorderhub.domain.entity.StockMovement;
import com.fastorderhub.domain.enums.StockMovementType;
import com.fastorderhub.domain.repository.InventoryRepository;
import com.fastorderhub.domain.repository.StockMovementRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;
    private final StockMovementRepository stockMovementRepository;
    private final AuditService auditService;

    public InventoryService(InventoryRepository inventoryRepository, StockMovementRepository stockMovementRepository, AuditService auditService) {
        this.inventoryRepository = inventoryRepository;
        this.stockMovementRepository = stockMovementRepository;
        this.auditService = auditService;
    }

    public List<InventoryResponse> listByUnit(Long unitId) {
        return inventoryRepository.findByUnitId(unitId).stream()
                .map(i -> new InventoryResponse(i.getProduct().getId(), i.getProduct().getNome(), i.getQuantidadeDisponivel()))
                .toList();
    }

    @Transactional
    public void baixarEstoque(Long unitId, Long productId, int quantidade, String motivo) {
        var inventory = inventoryRepository.findByUnitIdAndProductId(unitId, productId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "ESTOQUE_NAO_ENCONTRADO", "Estoque não encontrado para o produto na unidade."));

        if (inventory.getQuantidadeDisponivel() < quantidade) {
            throw new ApiException(HttpStatus.CONFLICT, "ESTOQUE_INSUFICIENTE", "Não há quantidade suficiente para um ou mais itens.");
        }

        inventory.setQuantidadeDisponivel(inventory.getQuantidadeDisponivel() - quantidade);
        inventoryRepository.save(inventory);

        StockMovement movement = new StockMovement();
        movement.setInventory(inventory);
        movement.setTipo(StockMovementType.SAIDA);
        movement.setQuantidade(quantidade);
        movement.setMotivo(motivo);
        stockMovementRepository.save(movement);

        auditService.registrar("BAIXA_ESTOQUE", "INVENTORY", inventory.getId().toString(), motivo);
    }
}
