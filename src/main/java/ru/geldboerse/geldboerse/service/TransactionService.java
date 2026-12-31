package ru.geldboerse.geldboerse.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.geldboerse.geldboerse.dto.CategoryResponse;
import ru.geldboerse.geldboerse.dto.TransactionRequest;
import ru.geldboerse.geldboerse.dto.TransactionResponse;
import ru.geldboerse.geldboerse.entity.Category;
import ru.geldboerse.geldboerse.entity.Transaction;
import ru.geldboerse.geldboerse.entity.TransactionType;
import ru.geldboerse.geldboerse.repository.CategoryRepository;
import ru.geldboerse.geldboerse.repository.TransactionRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final CategoryRepository categoryRepository;

    public List<TransactionResponse> getAll(TransactionType type) {
        List<Transaction> responses;

        if (type == null) {
            responses = transactionRepository.findAll();
        } else {
            responses = transactionRepository.findAllByType(type);
        }

        return responses.stream().map(this::toResponse).toList();
    }

    public TransactionResponse getById(Long id) {
        Transaction transaction = transactionRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("A transaction with such an ID was not found"));

        return toResponse(transaction);
    }

    @Transactional
    public TransactionResponse create(TransactionRequest request) {
        Category category = categoryRepository.findById(request.categoryId()).orElseThrow(() -> new EntityNotFoundException("The category was not found"));

        Transaction transaction = new Transaction();
        transaction.setCategory(category);
        transaction.setType(request.type());
        transaction.setAmount(request.amount());

        Transaction savedTransaction = transactionRepository.save(transaction);

        return toResponse(savedTransaction);
    }

    @Transactional
    public TransactionResponse update(Long id, TransactionRequest request) {
        Transaction transaction = transactionRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("A transaction with such an ID was not found"));

        if (transaction.getCategory().getId().equals(request.categoryId())) {
            transaction.setType(request.type());
            transaction.setAmount(request.amount());
        } else {
            Category category = categoryRepository.findById(request.categoryId()).orElseThrow(() -> new EntityNotFoundException("The category was not found"));
            transaction.setCategory(category);
            transaction.setType(request.type());
            transaction.setAmount(request.amount());
        }

        return toResponse(transaction);
    }

    @Transactional
    public void delete(Long id) {
        Transaction transaction = transactionRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("A transaction with such an ID was not found"));

        transactionRepository.delete(transaction);
    }

    private TransactionResponse toResponse(Transaction transaction) {
        CategoryResponse categoryResponse = new CategoryResponse(transaction.getCategory().getId(), transaction.getCategory().getName());

        return new TransactionResponse(transaction.getId(), categoryResponse, transaction.getType(), transaction.getAmount(), transaction.getCreatedAt());
    }
}
