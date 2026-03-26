package com.abbass.inventory.vehicle.mapper;

import com.abbass.inventory.vehicle.domain.Vehicle;
import com.abbass.inventory.vehicle.dto.VehicleRequest;
import com.abbass.inventory.vehicle.dto.VehicleResponse;

public class VehicleMapper {

    public static Vehicle toEntity(VehicleRequest request) {
        Vehicle v = new Vehicle();
        v.setDealerId(request.getDealerId());
        v.setModel(request.getModel());
        v.setPrice(request.getPrice());
        v.setStatus(request.getStatus());
        return v;
    }

    public static VehicleResponse toResponse(Vehicle v) {
        return VehicleResponse.builder()
                .id(v.getId())
                .dealerId(v.getDealerId())
                .model(v.getModel())
                .price(v.getPrice())
                .status(v.getStatus())
                .build();
    }
}