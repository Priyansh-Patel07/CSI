package com.csi.suffix.Service;

import com.csi.suffix.Entity.Contest;
import com.csi.suffix.Entity.Leaderboard;
import com.csi.suffix.Entity.User;
import com.csi.suffix.Repository.ContestRepository;
import com.csi.suffix.Repository.LeaderboardRepository;
import com.csi.suffix.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AdminService {

    private final ContestRepository contestRepo;
    private final LeaderboardRepository leaderboardRepo;
    private final UserRepository userRepo;

    public AdminService(ContestRepository contestRepo,
                        LeaderboardRepository leaderboardRepo,
                        UserRepository userRepo) {
        this.contestRepo = contestRepo;
        this.leaderboardRepo = leaderboardRepo;
        this.userRepo = userRepo;
    }

    // Create contest
    public Contest createContest(Contest contest) {
        contest.setActive(false);
        return contestRepo.save(contest);
    }

    // Start contest
    public void startContest(Long contestId) {
        Contest contest = contestRepo.findById(contestId)
                .orElseThrow();

        contest.setActive(true);
        contest.setStartTime(LocalDateTime.now());
        contestRepo.save(contest);
    }

    // Stop contest
    public void stopContest(Long contestId) {
        Contest contest = contestRepo.findById(contestId)
                .orElseThrow();

        contest.setActive(false);
        contest.setEndTime(LocalDateTime.now());
        contestRepo.save(contest);
    }

    // All contests
    public List<Contest> getAllContests() {
        return contestRepo.findAll();
    }

    // Leaderboard
    public List<Leaderboard> getLeaderboard(Long contestId) {
        return leaderboardRepo.findByContestIdOrderByScoreDesc(contestId);
    }

    // All users
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }
}