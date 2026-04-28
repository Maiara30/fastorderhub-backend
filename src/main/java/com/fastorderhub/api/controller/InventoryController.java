package com.fastorderhub.api.controller;

import com.fastorderhub.api.dto.inventory.InventoryResponse;
import com.fastorderhub.application.service.InventoryService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/estoque")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) { this.inventoryService = inventoryService; }

    @GetMapping("/unidade/{unitId}")
    @PreAuthorize("hasAnyRole('ADMIN','GERENTE','ATENDENTE')")
    public List<InventoryResponse> byUnit(@PathVariable Long unitId) {
        return inventoryService.listByUnit(unitId);
    }
}
