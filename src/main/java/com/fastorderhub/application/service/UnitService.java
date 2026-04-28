package com.fastorderhub.application.service;

import com.fastorderhub.api.dto.product.MenuItemResponse;
import com.fastorderhub.api.dto.unit.UnitResponse;
import com.fastorderhub.domain.repository.UnitMenuItemRepository;
import com.fastorderhub.domain.repository.UnitRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UnitService {
    private final UnitRepository unitRepository;
    private final UnitMenuItemRepository unitMenuItemRepository;

    public UnitService(UnitRepository unitRepository, UnitMenuItemRepository unitMenuItemRepository) {
        this.unitRepository = unitRepository;
        this.unitMenuItemRepository = unitMenuItemRepository;
    }

    public List<UnitResponse> listUnits() {
        return unitRepository.findAll().stream()
                .map(u -> new UnitResponse(u.getId(), u.getNome(), u.getEndereco(), u.getCodigo()))
                .toList();
    }

    public List<MenuItemResponse> menuByUnit(Long unitId) {
        return unitMenuItemRepository.findMenuByUnitId(unitId).stream()
                .map(item -> new MenuItemResponse(
                        item.getProduct().getId(),
                        item.getProduct().getNome(),
                        item.getProduct().getDescricao(),
                        item.getPrecoOverride() != null ? item.getPrecoOverride() : item.getProduct().getPrecoBase(),
                        item.isDisponivel()
                ))
                .toList();
    }
}
