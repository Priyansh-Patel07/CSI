package com.csi.suffix.Service;

import com.csi.suffix.Entity.*;
import com.csi.suffix.Repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ContestService {

    private final ContestRepository contestRepo;
    private final UserRepository userRepo;
    private final LeaderboardRepository leaderboardRepo;

    public ContestService(ContestRepository contestRepo,
                          UserRepository userRepo,
                          LeaderboardRepository leaderboardRepo) {
        this.contestRepo = contestRepo;
        this.userRepo = userRepo;
        this.leaderboardRepo = leaderboardRepo;
    }

    // Create Contest
    public Contest createContest(String name, LocalDateTime start, LocalDateTime end) {
        Contest contest = new Contest();
        contest.setName(name);
        contest.setStartTime(start);
        contest.setEndTime(end);
        contest.setActive(true);

        return contestRepo.save(contest);
    }

    // Initialize leaderboard for all users
    public void initializeLeaderboard(Long contestId) {
        Contest contest = contestRepo.findById(contestId)
                .orElseThrow();

        List<User> users = userRepo.findAll();

        for (User user : users) {
            Leaderboard lb = new Leaderboard();
            lb.setContest(contest);
            lb.setUser(user);
            lb.setScore(0);
            lb.setSolved(0);
            lb.setPenalty(0);

            leaderboardRepo.save(lb);
        }
    }

    // Get leaderboard
    public List<Leaderboard> getLeaderboard(Long contestId) {
        return leaderboardRepo.findByContestIdOrderByScoreDesc(contestId);
    }
}