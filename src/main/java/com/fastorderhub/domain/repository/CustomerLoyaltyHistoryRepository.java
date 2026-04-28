package com.fastorderhub.domain.repository;

import com.fastorderhub.domain.entity.CustomerLoyaltyHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerLoyaltyHistoryRepository extends JpaRepository<CustomerLoyaltyHistory, Long> {

}
