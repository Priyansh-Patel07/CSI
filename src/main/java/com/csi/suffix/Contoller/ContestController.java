package com.csi.suffix.Contoller;

import com.csi.suffix.Entity.Contest;
import com.csi.suffix.Entity.Leaderboard;
import com.csi.suffix.Service.ContestService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/contest")
public class ContestController {

    private final ContestService contestService;

    public ContestController(ContestService contestService) {
        this.contestService = contestService;
    }

    // Create contest
    @PostMapping("/create")
    public Contest createContest(
            @RequestParam String name,
            @RequestParam String start,
            @RequestParam String end
    ) {
        return contestService.createContest(
                name,
                LocalDateTime.parse(start),
                LocalDateTime.parse(end)
        );
    }

    // Initialize leaderboard
    @PostMapping("/{contestId}/init")
    public String initLeaderboard(@PathVariable Long contestId) {
        contestService.initializeLeaderboard(contestId);
        return "Leaderboard Initialized!";
    }

    // Get leaderboard
    @GetMapping("/{contestId}/leaderboard")
    public List<Leaderboard> getLeaderboard(@PathVariable Long contestId) {
        return contestService.getLeaderboard(contestId);
    }
}