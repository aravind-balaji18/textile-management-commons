package com.aarudh.export_management.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UpdateCustomerRequest(
        @NotBlank String name,
        @Email String email,
        String phone,
        String officeAddress,
        String shippingAddress,
        String gstNumber
) {}
