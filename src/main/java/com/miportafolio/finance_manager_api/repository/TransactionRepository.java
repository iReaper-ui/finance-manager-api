package com.miportafolio.finance_manager_api.repository;

import com.miportafolio.finance_manager_api.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    // Para obtener el historial de movimientos de una cuenta específica
    List<Transaction> findByAccountIdOrderByDateDesc(Long accountId);
}