package com.csi.suffix.Service;

import com.csi.suffix.Entity.Contest;
import com.csi.suffix.Entity.Leaderboard;
import com.csi.suffix.Repository.ContestRepository;
import com.csi.suffix.Repository.LeaderboardRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class LiveContestService {

    private final ContestRepository contestRepo;
    private final LeaderboardRepository leaderboardRepo;
    private final RatingService ratingService;
    private final LeaderboardSocketService socketService; // ✅ NEW

    public LiveContestService(
            ContestRepository contestRepo,
            LeaderboardRepository leaderboardRepo,
            RatingService ratingService,
            LeaderboardSocketService socketService   // ✅ Injected
    ) {
        this.contestRepo = contestRepo;
        this.leaderboardRepo = leaderboardRepo;
        this.ratingService = ratingService;
        this.socketService = socketService;
    }

    // 🔁 STEP 5.4 — Live Score Update (every 2 minutes)
    @Scheduled(fixedRate = 120000)
    public void updateLiveScores() {

        List<Contest> activeContests = contestRepo.findAll()
                .stream()
                .filter(Contest::isActive)
                .toList();

        for (Contest contest : activeContests) {
            updateLeaderboard(contest);

            // ✅ STEP 8.4 — Send live leaderboard update
            socketService.sendLeaderboardUpdate(contest.getId());
        }
    }

    private void updateLeaderboard(Contest contest) {

        List<Leaderboard> entries =
                leaderboardRepo.findByContestIdOrderByScoreDesc(contest.getId());

        for (Leaderboard lb : entries) {

            // TODO: Fetch CF submissions
            int solved = 0;
            int penalty = 0;

            lb.setSolved(solved);
            lb.setPenalty(penalty);
            lb.setScore(solved * 100 - penalty);

            leaderboardRepo.save(lb);
        }
    }

    // ✅ STEP 5.5 — AUTO STOP CONTEST & UPDATE RATING
    @Transactional
    @Scheduled(fixedRate = 60000)
    public void stopExpiredContests() {

        List<Contest> contests = contestRepo.findAll();

        for (Contest contest : contests) {

            if (contest.isActive()
                    && contest.getEndTime().isBefore(LocalDateTime.now())) {

                // 1️⃣ Stop contest
                contest.setActive(false);
                contestRepo.save(contest);

                // 2️⃣ Update ratings
                ratingService.updateRatings(contest.getId());

                // 3️⃣ Push final leaderboard
                socketService.sendLeaderboardUpdate(contest.getId());

                System.out.println("✅ Contest ended & ratings updated: "
                        + contest.getName());
            }
        }
    }
}