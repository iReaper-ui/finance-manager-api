package com.miportafolio.finance_manager_api.repository;

import com.miportafolio.finance_manager_api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Un método personalizado para cuando busquemos por correo en el futuro
    Optional<User> findByEmail(String email);
}
