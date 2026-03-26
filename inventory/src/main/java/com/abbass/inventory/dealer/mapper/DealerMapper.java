package com.abbass.inventory.dealer.mapper;

import com.abbass.inventory.dealer.domain.Dealer;
import com.abbass.inventory.dealer.dto.DealerRequest;
import com.abbass.inventory.dealer.dto.DealerResponse;

public class DealerMapper {

    public static Dealer toEntity(DealerRequest request) {
        Dealer dealer = new Dealer();
        dealer.setName(request.getName());
        dealer.setEmail(request.getEmail());
        dealer.setSubscriptionType(request.getSubscriptionType());
        return dealer;
    }

    public static DealerResponse toResponse(Dealer dealer) {
        return DealerResponse.builder()
                .id(dealer.getId())
                .name(dealer.getName())
                .email(dealer.getEmail())
                .subscriptionType(dealer.getSubscriptionType())
                .build();
    }
}