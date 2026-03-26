package com.abbass.inventory.dealer.repository;

import com.abbass.inventory.dealer.domain.Dealer;
import com.abbass.inventory.dealer.domain.SubscriptionType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DealerRepository extends JpaRepository<Dealer, UUID> {
    long countBySubscriptionType(SubscriptionType type);
}
