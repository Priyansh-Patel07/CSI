package com.csi.suffix.Repository;

import com.csi.suffix.Entity.Contest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContestRepository extends JpaRepository<Contest, Long> {
}