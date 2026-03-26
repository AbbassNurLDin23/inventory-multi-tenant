package com.abbass.inventory.vehicle.service;

import com.abbass.inventory.common.tenant.TenantContext;
import com.abbass.inventory.dealer.repository.DealerRepository;
import com.abbass.inventory.vehicle.domain.Vehicle;
import com.abbass.inventory.vehicle.domain.VehicleStatus;
import com.abbass.inventory.vehicle.dto.VehicleRequest;
import com.abbass.inventory.vehicle.dto.VehicleResponse;
import com.abbass.inventory.vehicle.mapper.VehicleMapper;
import com.abbass.inventory.vehicle.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import com.abbass.inventory.common.exception.NotFoundException;
import com.abbass.inventory.common.exception.ForbiddenException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class VehicleService {

    private final VehicleRepository vehicleRepository;
    private final DealerRepository dealerRepository;

    // ✅ CREATE
    public VehicleResponse create(VehicleRequest request) {
        // 🔥 Validate dealer exists + belongs to tenant
        var dealer = dealerRepository.findById(request.getDealerId())
                .orElseThrow(() -> new NotFoundException("Dealer not found"));

        if (!dealer.getTenantId().equals(TenantContext.getTenant())) {
            throw new ForbiddenException("Forbidden");
        }

        Vehicle vehicle = VehicleMapper.toEntity(request);
        vehicle.setTenantId(TenantContext.getTenant());;

        vehicle = vehicleRepository.save(vehicle);

        return VehicleMapper.toResponse(vehicle);
    }

    // ✅ GET BY ID (WITH TENANT CHECK 🔥)
    public VehicleResponse getById(UUID id) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Vehicle not found"));

        // 🔥 tenant validation
        if (!vehicle.getTenantId().equals(TenantContext.getTenant())) {
            throw new ForbiddenException("Forbidden");
        }

        return VehicleMapper.toResponse(vehicle);
    }

    // ✅ GET ALL WITH FILTERS + PAGINATION
    public Page<VehicleResponse> getAll(
            String model,
            VehicleStatus status,
            Double priceMin,
            Double priceMax,
            String subscription,
            String sortBy,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));

        Page<Vehicle> vehiclesPage = vehicleRepository.findAll(pageable);

        List<VehicleResponse> filtered = vehiclesPage.getContent()
                .stream()
                .filter(v -> v.getTenantId().equals(TenantContext.getTenant()))
                .filter(v -> model == null || v.getModel().contains(model))
                .filter(v -> status == null || v.getStatus() == status)
                .filter(v -> priceMin == null || v.getPrice() >= priceMin)
                .filter(v -> priceMax == null || v.getPrice() <= priceMax)
                .filter(v -> {
                    if (subscription == null) return true;

                    return dealerRepository.findById(v.getDealerId())
                            .map(d -> d.getSubscriptionType().name().equals(subscription))
                            .orElse(false);
                })
                .map(VehicleMapper::toResponse)
                .toList();

        return new PageImpl<>(filtered, pageable, vehiclesPage.getTotalElements());
    }

    // ✅ UPDATE
    public VehicleResponse update(UUID id, VehicleRequest request) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Vehicle not found"));

        if (!vehicle.getTenantId().equals(TenantContext.getTenant())) {
            throw new ForbiddenException("Forbidden");
        }

        // 🔥 NEW PART (ADD THIS)
        var dealer = dealerRepository.findById(request.getDealerId())
                .orElseThrow(() -> new NotFoundException("Dealer not found"));

        if (!dealer.getTenantId().equals(TenantContext.getTenant())) {
            throw new ForbiddenException("Forbidden");
        }

        // 🔥 Update fields
        vehicle.setDealerId(request.getDealerId());
        vehicle.setModel(request.getModel());
        vehicle.setPrice(request.getPrice());
        vehicle.setStatus(request.getStatus());

        vehicle = vehicleRepository.save(vehicle);

        return VehicleMapper.toResponse(vehicle);
    }

    // ✅ DELETE
    public void delete(UUID id) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Vehicle not found"));

        if (!vehicle.getTenantId().equals(TenantContext.getTenant())) {
            throw new ForbiddenException("Forbidden");
        }

        vehicleRepository.delete(vehicle);
    }
}