package ru.geldboerse.geldboerse.dto;

import ru.geldboerse.geldboerse.entity.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionResponse(Long id, CategoryResponse categoryResponse, TransactionType type, BigDecimal amount,
                                  LocalDateTime createdAt) {}
