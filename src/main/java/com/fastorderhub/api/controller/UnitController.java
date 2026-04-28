package com.fastorderhub.api.controller;

import com.fastorderhub.api.dto.product.MenuItemResponse;
import com.fastorderhub.api.dto.unit.UnitResponse;
import com.fastorderhub.application.service.UnitService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/unidades")
public class UnitController {

    private final UnitService unitService;

    public UnitController(UnitService unitService) { this.unitService = unitService; }

    @GetMapping
    public List<UnitResponse> list() {
        return unitService.listUnits();
    }

    @GetMapping("/{id}/cardapio")
    public List<MenuItemResponse> menu(@PathVariable("id") Long id) {
        return unitService.menuByUnit(id);
    }
}
