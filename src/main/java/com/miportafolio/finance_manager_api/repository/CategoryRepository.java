package com.miportafolio.finance_manager_api.repository;

import com.miportafolio.finance_manager_api.model.Category;
import com.miportafolio.finance_manager_api.model.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    // Permite filtrar categorías según si son de ingresos o egresos
    List<Category> findByType(TransactionType type);
}