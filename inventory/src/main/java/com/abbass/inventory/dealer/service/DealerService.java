package com.abbass.inventory.dealer.service;

import com.abbass.inventory.common.tenant.TenantContext;
import com.abbass.inventory.dealer.domain.Dealer;
import com.abbass.inventory.dealer.dto.DealerRequest;
import com.abbass.inventory.dealer.dto.DealerResponse;
import com.abbass.inventory.dealer.mapper.DealerMapper;
import com.abbass.inventory.dealer.repository.DealerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.*;
import com.abbass.inventory.common.exception.NotFoundException;
import com.abbass.inventory.common.exception.ForbiddenException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DealerService {

    private final DealerRepository dealerRepository;

    // ✅ CREATE
    public DealerResponse create(DealerRequest request) {
        Dealer dealer = DealerMapper.toEntity(request);

        // Set tenant
        dealer.setTenantId(TenantContext.getTenant());

        dealer = dealerRepository.save(dealer);

        return DealerMapper.toResponse(dealer);
    }

    // ✅ GET BY ID
    public DealerResponse getById(UUID id) {
        Dealer dealer = dealerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Dealer not found"));

        // Tenant check
        if (!dealer.getTenantId().equals(TenantContext.getTenant())) {
            throw new ForbiddenException("Forbidden");
        }

        return DealerMapper.toResponse(dealer);
    }

    // ✅ GET All
    public Page<DealerResponse> getAll(int page, int size, String sortBy) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));

        Page<Dealer> dealersPage = dealerRepository.findAll(pageable);

        List<DealerResponse> filtered = dealersPage.getContent()
                .stream()
                .filter(d -> d.getTenantId().equals(TenantContext.getTenant()))
                .map(DealerMapper::toResponse)
                .toList();

        return new PageImpl<>(filtered, pageable, dealersPage.getTotalElements());
    }

    // ✅ Update
    public DealerResponse update(UUID id, DealerRequest request) {

        Dealer dealer = dealerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Dealer not found"));

        // Tenant check
        if (!dealer.getTenantId().equals(TenantContext.getTenant())) {
            throw new ForbiddenException("Forbidden");
        }

        dealer.setName(request.getName());
        dealer.setEmail(request.getEmail());
        dealer.setSubscriptionType(request.getSubscriptionType());

        dealer = dealerRepository.save(dealer);

        return DealerMapper.toResponse(dealer);
    }

    // ✅ DELETE
    public void delete(UUID id) {
        Dealer dealer = dealerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Dealer not found"));

        // Tenant check
        if (!dealer.getTenantId().equals(TenantContext.getTenant())) {
            throw new ForbiddenException("Forbidden");
        }

        dealerRepository.delete(dealer);
    }
}