package com.abbass.inventory.vehicle.dto;

import com.abbass.inventory.vehicle.domain.VehicleStatus;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class VehicleResponse {

    private UUID id;
    private UUID dealerId;
    private String model;
    private Double price;
    private VehicleStatus status;
}