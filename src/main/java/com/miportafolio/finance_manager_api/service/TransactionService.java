package com.miportafolio.finance_manager_api.service;

import com.miportafolio.finance_manager_api.model.Transaction;
import java.util.List;

public interface TransactionService {
    Transaction createTransaction(Long accountId, Long categoryId, Transaction transaction);
    List<Transaction> getAccountHistory(Long accountId);
}