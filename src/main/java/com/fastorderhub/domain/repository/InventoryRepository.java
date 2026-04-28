package com.fastorderhub.domain.repository;

import java.util.List;
import java.util.Optional;
import com.fastorderhub.domain.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {
    Optional<Inventory> findByUnitIdAndProductId(Long unitId, Long productId);
    List<Inventory> findByUnitId(Long unitId);
}
