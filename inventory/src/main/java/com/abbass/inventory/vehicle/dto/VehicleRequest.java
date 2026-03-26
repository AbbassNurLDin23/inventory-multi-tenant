package com.abbass.inventory.vehicle.dto;

import com.abbass.inventory.vehicle.domain.VehicleStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class VehicleRequest {

    @NotNull
    private UUID dealerId;

    @NotBlank
    private String model;

    @NotNull
    private Double price;

    @NotNull
    private VehicleStatus status;
}