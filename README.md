# Dealer & Vehicle Inventory Module

## Features
- Multi-tenant support via X-Tenant-Id
- Dealer & Vehicle CRUD
- Filtering, pagination, sorting
- Subscription-based filtering
- Admin reporting endpoint

## Security
- Admin endpoint requires GLOBAL_ADMIN role

## Notes
- Admin count endpoint returns aggregated counts across ALL tenants (global scope).
