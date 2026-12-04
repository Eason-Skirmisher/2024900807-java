package com.bubbletea;

import jakarta.validation.constraints.NotNull;

public record OrderRequest(@NotNull Long customerId) {
}