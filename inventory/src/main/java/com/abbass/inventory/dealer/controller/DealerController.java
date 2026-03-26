package com.abbass.inventory.dealer.controller;

import com.abbass.inventory.dealer.dto.DealerRequest;
import com.abbass.inventory.dealer.dto.DealerResponse;
import com.abbass.inventory.dealer.service.DealerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/dealers")
@RequiredArgsConstructor
public class DealerController {

    private final DealerService dealerService;

    @GetMapping
    public Page<DealerResponse> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy
    ) {
        return dealerService.getAll(page, size, sortBy);
    }

    @PostMapping
    public DealerResponse create(@RequestBody @Valid DealerRequest request) {
        return dealerService.create(request);
    }

    @PatchMapping("/{id}")
    public DealerResponse update(@PathVariable UUID id,
                                 @RequestBody @Valid DealerRequest request) {
        return dealerService.update(id, request);
    }

    @GetMapping("/{id}")
    public DealerResponse getById(@PathVariable UUID id) {
        return dealerService.getById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        dealerService.delete(id);
    }
}