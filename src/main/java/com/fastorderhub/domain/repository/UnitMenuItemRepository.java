package com.fastorderhub.domain.repository;

import com.fastorderhub.domain.entity.UnitMenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UnitMenuItemRepository extends JpaRepository<UnitMenuItem, Long> {

    @Query("""
        select umi
        from UnitMenuItem umi
        join fetch umi.product p
        where umi.unit.id = :unitId
          and umi.disponivel = true
          and p.ativo = true
    """)
    List<UnitMenuItem> findMenuByUnitId(@Param("unitId") Long unitId);

    @Query("""
        select umi
        from UnitMenuItem umi
        join fetch umi.product p
        where umi.unit.id = :unitId
          and p.id = :productId
    """)
    Optional<UnitMenuItem> findByUnitIdAndProductId(
            @Param("unitId") Long unitId,
            @Param("productId") Long productId
    );
}