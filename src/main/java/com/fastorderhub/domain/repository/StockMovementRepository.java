package com.fastorderhub.domain.repository;

import com.fastorderhub.domain.entity.StockMovement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockMovementRepository extends JpaRepository<StockMovement, Long> {

}
