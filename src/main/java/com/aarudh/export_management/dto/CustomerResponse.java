package com.aarudh.export_management.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record CustomerResponse(
        UUID id,
        String name,
        String email,
        String phone,
        String officeAddress,
        String shippingAddress,
        String gstNumber,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
