package com.fastorderhub.domain.repository;

import java.util.Optional;
import com.fastorderhub.domain.entity.CustomerLoyalty;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerLoyaltyRepository extends JpaRepository<CustomerLoyalty, Long> {
    Optional<CustomerLoyalty> findByUserId(Long userId);
}
