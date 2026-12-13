package io.github.rayirving.sceneit.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID userId;

    private String username;

    private Instant createdAt;

    private String firebaseUid;

    protected User() {
    }

    public User(String username, String firebaseUid) {
        this.username = username;
        this.firebaseUid = firebaseUid;
        this.createdAt = Instant.now();
    }

    public UUID getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFirebaseUid() {
        return firebaseUid;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

}
