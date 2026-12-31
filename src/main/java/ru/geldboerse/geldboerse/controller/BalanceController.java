package ru.geldboerse.geldboerse.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.geldboerse.geldboerse.dto.BalanceResponse;
import ru.geldboerse.geldboerse.service.BalanceService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/balance")
public class BalanceController {
    private final BalanceService service;

    @GetMapping
    public ResponseEntity<BalanceResponse> getBalance() {
        return ResponseEntity.ok(service.getBalance());
    }
}
