package ru.geldboerse.geldboerse.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.geldboerse.geldboerse.dto.BalanceResponse;
import ru.geldboerse.geldboerse.repository.TransactionRepository;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BalanceService {
    private final TransactionRepository repository;

    public BalanceResponse getBalance() {
        return toResponse(repository.getBalance());
    }

    private BalanceResponse toResponse(BigDecimal balance) {
        return new BalanceResponse(balance);
    }
}
