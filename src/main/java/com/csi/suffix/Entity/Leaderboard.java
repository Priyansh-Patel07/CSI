package com.csi.suffix.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "leaderboard")
@Data
public class Leaderboard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int solved;
    private int penalty;
    private int score;
    private int rankNo;

    @ManyToOne
    private User user;

    @ManyToOne
    private Contest contest;
}