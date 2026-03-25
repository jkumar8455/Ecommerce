package com.jkc.entities;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 30)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    // Avatar (Embedded like Mongo object)
    @Embedded
    private Avatar avatar;

    @Column(nullable = false)
    private String role = "user";

    @CreationTimestamp
    private Instant createdAt;

    private String resetPasswordToken;

    private LocalDateTime resetPasswordExpire;
}
