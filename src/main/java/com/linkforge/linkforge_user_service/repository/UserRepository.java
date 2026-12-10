package com.linkforge.linkforge_user_service.repository;


import com.linkforge.linkforge_user_service.entity.User;
import com.linkforge.linkforge_user_service.enums.AccountStatus;
import com.linkforge.linkforge_user_service.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
Optional<User> findByEmailIgnoreCase(String email);
boolean existsByEmailIgnoreCase(String email);
long countByRole(Role role);
long countByAccountStatus(AccountStatus accountStatus);

}
