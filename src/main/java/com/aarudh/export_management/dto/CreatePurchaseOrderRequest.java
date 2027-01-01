package com.aarudh.export_management.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;
import com.aarudh.export_management.model.enums.OrderType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record CreatePurchaseOrderRequest(

        @NotBlank
        String poNumber,

        @NotNull
        UUID customerId,

        @NotNull
        LocalDate deliveryDate,

        OrderType orderType,

        @DecimalMin("0.0") BigDecimal allocatedPurchaseAmount,
        String workflowTemplate
) {
    public CreatePurchaseOrderRequest(String poNumber, UUID customerId, LocalDate deliveryDate,
                                      OrderType orderType, BigDecimal allocatedPurchaseAmount) {
        this(poNumber, customerId, deliveryDate, orderType, allocatedPurchaseAmount, null);
    }
}
