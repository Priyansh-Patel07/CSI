package com.csi.suffix.Controller;

import com.csi.suffix.Entity.Contest;
import com.csi.suffix.Entity.Leaderboard;
import com.csi.suffix.Entity.User;
import com.csi.suffix.Service.AdminService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // 1️⃣ Create Contest
    @PostMapping("/contest/create")
    public Contest createContest(@RequestBody Contest contest) {
        return adminService.createContest(contest);
    }

    // 2️⃣ Start Contest
    @PostMapping("/contest/start/{id}")
    public String startContest(@PathVariable Long id) {
        adminService.startContest(id);
        return "Contest Started Successfully";
    }

    // 3️⃣ Stop Contest
    @PostMapping("/contest/stop/{id}")
    public String stopContest(@PathVariable Long id) {
        adminService.stopContest(id);
        return "Contest Stopped Successfully";
    }

    // 4️⃣ View All Contests
    @GetMapping("/contest/all")
    public List<Contest> getAllContests() {
        return adminService.getAllContests();
    }

    // 5️⃣ View Leaderboard
    @GetMapping("/leaderboard/{contestId}")
    public List<Leaderboard> getLeaderboard(@PathVariable Long contestId) {
        return adminService.getLeaderboard(contestId);
    }

    // 6️⃣ View All Users
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return adminService.getAllUsers();
    }
}