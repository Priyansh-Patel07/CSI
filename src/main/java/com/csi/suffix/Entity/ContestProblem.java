package com.csi.suffix.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "contest_problem")
@Data
public class ContestProblem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String problemId; // e.g. 1843A

    @ManyToOne
    private Contest contest;
}
