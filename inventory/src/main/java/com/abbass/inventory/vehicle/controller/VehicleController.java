package com.abbass.inventory.vehicle.controller;

import com.abbass.inventory.vehicle.domain.VehicleStatus;
import com.abbass.inventory.vehicle.dto.VehicleRequest;
import com.abbass.inventory.vehicle.dto.VehicleResponse;
import com.abbass.inventory.vehicle.service.VehicleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/vehicles")
@RequiredArgsConstructor
public class VehicleController {

    private final VehicleService vehicleService;

    // ✅ CREATE
    @PostMapping
    public VehicleResponse create(@RequestBody @Valid VehicleRequest request) {
        return vehicleService.create(request);
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public VehicleResponse getById(@PathVariable UUID id) {
        return vehicleService.getById(id);
    }

    // ✅ GET ALL WITH FILTERS
    @GetMapping
    public Page<VehicleResponse> getAll(
            @RequestParam(required = false) String model,
            @RequestParam(required = false) VehicleStatus status,
            @RequestParam(required = false) Double priceMin,
            @RequestParam(required = false) Double priceMax,
            @RequestParam(required = false) String subscription,
            @RequestParam(defaultValue = "price") String sortBy,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return vehicleService.getAll(
                model, status, priceMin, priceMax,
                subscription, sortBy, page, size
        );
    }

    // ✅ UPDATE
    @PatchMapping("/{id}")
    public VehicleResponse update(@PathVariable UUID id,
                                  @RequestBody @Valid VehicleRequest request) {
        return vehicleService.update(id, request);
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        vehicleService.delete(id);
    }
}