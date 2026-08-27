package com.wing.customerservice.model;

import jakarta.validation.constraints.NotNull;

public record ChangeStatusRequest(
        @NotNull(message = "status is required")
        Status status
) {
}


