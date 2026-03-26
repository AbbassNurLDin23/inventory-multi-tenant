package com.abbass.inventory.admin.service;

import com.abbass.inventory.dealer.domain.SubscriptionType;
import com.abbass.inventory.dealer.repository.DealerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final DealerRepository dealerRepository;

    public Map<String, Long> countBySubscription() {

        return Arrays.stream(SubscriptionType.values())
                .collect(Collectors.toMap(
                        Enum::name,
                        type -> dealerRepository.countBySubscriptionType(type)
                ));
    }
}