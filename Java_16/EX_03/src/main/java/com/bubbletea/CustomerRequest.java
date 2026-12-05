package com.bubbletea;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CustomerRequest(@NotBlank String name, @NotNull CustomerType type) {
}