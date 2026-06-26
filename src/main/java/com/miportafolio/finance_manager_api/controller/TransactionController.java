package com.miportafolio.finance_manager_api.controller;

import com.miportafolio.finance_manager_api.model.Transaction;
import com.miportafolio.finance_manager_api.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    // Endpoint para registrar una nueva transacción (Ingreso o Gasto)
    // POST http://localhost:8085/api/transactions?accountId=1&categoryId=1
    @PostMapping
    public ResponseEntity<?> createTransaction(
            @RequestParam Long accountId,
            @RequestParam Long categoryId,
            @RequestBody Transaction transaction) {
        try {
            Transaction newTransaction = transactionService.createTransaction(accountId, categoryId, transaction);
            return new ResponseEntity<>(newTransaction, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            // Si la cuenta/categoría no existen o no hay saldo suficiente, atrapamos el error
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Endpoint para obtener el historial de una cuenta específica
    // GET http://localhost:8085/api/transactions/account/1
    @GetMapping("/account/{accountId}")
    public ResponseEntity<?> getAccountHistory(@PathVariable Long accountId) {
        try {
            List<Transaction> history = transactionService.getAccountHistory(accountId);
            return ResponseEntity.ok(history);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
