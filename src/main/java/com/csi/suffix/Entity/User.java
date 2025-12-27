package com.csi.suffix.Entity;

import com.csi.suffix.Entity.Role.Role;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true)
    private String email;

    @Column(unique = true)
    private String cfHandle;

    private Integer rating = 800;

    private boolean verified = false;

    // ✅ NEW FIELD
    @Enumerated(EnumType.STRING)
    private Role role;

    @ManyToOne
    @JoinColumn(name = "division_id")
    private Division division;
}