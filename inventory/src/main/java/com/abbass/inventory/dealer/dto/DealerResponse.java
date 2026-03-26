package com.abbass.inventory.dealer.dto;

import com.abbass.inventory.dealer.domain.SubscriptionType;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class DealerResponse {

    private UUID id;
    private String name;
    private String email;
    private SubscriptionType subscriptionType;
}