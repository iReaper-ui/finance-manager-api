package com.miportafolio.finance_manager_api.service.impl;

import com.miportafolio.finance_manager_api.model.*;
import com.miportafolio.finance_manager_api.repository.*;
import com.miportafolio.finance_manager_api.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final CategoryRepository categoryRepository;

    @Override
    @Transactional // Hace que si algo falla, no se guarde nada en la BD (Atomicidad)
    public Transaction createTransaction(Long accountId, Long categoryId, Transaction transaction) {
        // 1. Validar que la cuenta exista
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada con ID: " + accountId));

        // 2. Validar que la categoría exista
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada con ID: " + categoryId));

        // 3. Ajustar el saldo de la cuenta según el tipo de transacción
        if (transaction.getType() == TransactionType.EXPENSE) {
            // Validar si hay saldo suficiente para el gasto
            if (account.getBalance().compareTo(transaction.getAmount()) < 0) {
                throw new RuntimeException("Saldo insuficiente en la cuenta para realizar este gasto.");
            }
            // Restar saldo
            account.setBalance(account.getBalance().subtract(transaction.getAmount()));
        } else if (transaction.getType() == TransactionType.INCOME) {
            // Sumar saldo
            account.setBalance(account.getBalance().add(transaction.getAmount()));
        }

        // 4. Asignar relaciones y fecha actual
        transaction.setAccount(account);
        transaction.setCategory(category);
        transaction.setDate(LocalDateTime.now());

        // 5. Guardar la cuenta actualizada y la transacción
        accountRepository.save(account);
        return transactionRepository.save(transaction);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Transaction> getAccountHistory(Long accountId) {
        // Validar primero si la cuenta existe
        if (!accountRepository.existsById(accountId)) {
            throw new RuntimeException("Cuenta no encontrada con ID: " + accountId);
        }
        return transactionRepository.findByAccountIdOrderByDateDesc(accountId);
    }
}
