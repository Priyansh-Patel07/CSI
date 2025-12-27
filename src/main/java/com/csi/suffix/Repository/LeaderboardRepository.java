package com.csi.suffix.Repository;

import com.csi.suffix.Entity.Leaderboard;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeaderboardRepository extends JpaRepository<Leaderboard, Long> {
    List<Leaderboard> findByContestIdOrderByScoreDesc(Long contestId);
}
