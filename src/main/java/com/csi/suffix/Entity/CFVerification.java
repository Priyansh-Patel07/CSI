package com.csi.suffix.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cf_verification")
@Data
public class CFVerification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String token;
    private boolean verified = false;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}