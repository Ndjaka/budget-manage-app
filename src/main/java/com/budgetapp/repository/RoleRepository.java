
package com.budgetapp.repository;

import com.budgetapp.model.ERole;
import com.budgetapp.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    boolean existsByName(ERole name);
    Role findByName(ERole name);
}
