package com.fastorderhub.domain.repository;

import java.util.Optional;
import com.fastorderhub.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
