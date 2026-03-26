package com.abbass.inventory.dealer.domain;

import com.abbass.inventory.common.domain.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "dealers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Dealer extends BaseEntity {

    private String name;

    private String email;

    @Enumerated(EnumType.STRING)
    private SubscriptionType subscriptionType;
}