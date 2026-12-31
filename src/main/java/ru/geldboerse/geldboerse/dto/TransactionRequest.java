package ru.geldboerse.geldboerse.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import ru.geldboerse.geldboerse.entity.TransactionType;

import java.math.BigDecimal;

public record TransactionRequest(
        @NotNull Long categoryId,
        @NotNull TransactionType type,
        @NotNull @Positive BigDecimal amount) {}
