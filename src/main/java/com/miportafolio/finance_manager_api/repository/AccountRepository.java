package com.miportafolio.finance_manager_api.repository;

import com.miportafolio.finance_manager_api.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    // Esto nos servirá para traer solo las cuentas que le pertenecen a un usuario específico
    List<Account> findByUserId(Long userId);
}