package com.csi.suffix.Repository;

import com.csi.suffix.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByCfHandle(String cfHandle);
    Optional<User> findByEmail(String email);

}
