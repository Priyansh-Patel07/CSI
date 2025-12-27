package com.csi.suffix.Repository;

import com.csi.suffix.Entity.CFVerification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CFVerificationRepository extends JpaRepository<CFVerification, Long> {
    Optional<CFVerification> findByToken(String token);
}
