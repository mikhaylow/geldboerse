package ru.geldboerse.geldboerse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.geldboerse.geldboerse.entity.Transaction;
import ru.geldboerse.geldboerse.entity.TransactionType;

import java.math.BigDecimal;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    @Query(value = "SELECT COALESCE(SUM(CASE WHEN type = 'INCOME' THEN amount WHEN type = 'EXPENSE' THEN -amount END), 0) FROM transactions", nativeQuery = true)
    BigDecimal getBalance();

    List<Transaction> findAllByType(TransactionType type);
}
