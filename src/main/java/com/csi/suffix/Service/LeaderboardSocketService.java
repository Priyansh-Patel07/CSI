package com.csi.suffix.Service;

import com.csi.suffix.Entity.Leaderboard;
import com.csi.suffix.Repository.LeaderboardRepository;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaderboardSocketService {

    private final SimpMessagingTemplate messagingTemplate;
    private final LeaderboardRepository leaderboardRepo;

    public LeaderboardSocketService(SimpMessagingTemplate messagingTemplate,
                                    LeaderboardRepository leaderboardRepo) {
        this.messagingTemplate = messagingTemplate;
        this.leaderboardRepo = leaderboardRepo;
    }

    public void sendLeaderboardUpdate(Long contestId) {
        List<Leaderboard> leaderboard =
                leaderboardRepo.findByContestIdOrderByScoreDesc(contestId);

        messagingTemplate.convertAndSend(
                "/topic/leaderboard/" + contestId,
                leaderboard
        );
    }
}