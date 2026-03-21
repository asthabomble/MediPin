package com.medipin.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(length = 255)
    private String password;

    private String location;

    @Column(nullable = false)
    private String role;

    @Column(name = "profile_picture", length = 500)
    private String profilePicture;

    @Column(name = "auth_provider", length = 50, nullable = false)
    private String authProvider;

    // Compatibility methods
    public Long getId() {
        return userId;
    }

    public void setId(Long id) {
        this.userId = id;
    }
}
