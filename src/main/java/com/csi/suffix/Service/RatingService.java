package com.csi.suffix.Service;

import com.csi.suffix.Entity.Leaderboard;
import com.csi.suffix.Entity.User;
import com.csi.suffix.Repository.LeaderboardRepository;
import com.csi.suffix.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RatingService {

    private final UserRepository userRepo;
    private final LeaderboardRepository leaderboardRepo;

    public RatingService(UserRepository userRepo,
                         LeaderboardRepository leaderboardRepo) {
        this.userRepo = userRepo;
        this.leaderboardRepo = leaderboardRepo;
    }

    public void updateRatings(Long contestId) {

        List<Leaderboard> leaderboard =
                leaderboardRepo.findByContestIdOrderByScoreDesc(contestId);

        int totalPlayers = leaderboard.size();

        for (int i = 0; i < leaderboard.size(); i++) {

            Leaderboard lb = leaderboard.get(i);
            User user = lb.getUser();

            int rank = i + 1;
            int expectedRank = (totalPlayers + 1) / 2;

            int performance = expectedRank - rank;
            int ratingChange = performance * 10;

            int newRating = user.getRating() + ratingChange;

            user.setRating(Math.max(newRating, 0)); // prevent negative
            userRepo.save(user);
        }
    }
}