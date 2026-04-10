package Aviro_Group.demo.Model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "refresh_tokens")
public class RefreshToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, unique = true)
    private String token;

    @Column(nullable = false)
    private LocalDateTime expiry;

    @Column(name = "is_revoked", nullable = false)
    private Boolean isRevoked = false;

    // ─── Constructors ───
    public RefreshToken() {}

    public RefreshToken(Long id, User user, String token,
                        LocalDateTime expiry, Boolean isRevoked) {
        this.id = id;
        this.user = user;
        this.token = token;
        this.expiry = expiry;
        this.isRevoked = isRevoked;
    }

    // ─── Getters ───
    public Long getId()              { return id; }
    public User getUser()            { return user; }
    public String getToken()         { return token; }
    public LocalDateTime getExpiry() { return expiry; }
    public Boolean getIsRevoked()    { return isRevoked; }

    // ─── Setters ───
    public void setId(Long id)                  { this.id = id; }
    public void setUser(User user)              { this.user = user; }
    public void setToken(String token)          { this.token = token; }
    public void setExpiry(LocalDateTime expiry) { this.expiry = expiry; }
    public void setIsRevoked(Boolean isRevoked) { this.isRevoked = isRevoked; }

    // ─── Builder ───
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private User user;
        private String token;
        private LocalDateTime expiry;
        private Boolean isRevoked = false;

        public Builder id(Long id)                  { this.id = id; return this; }
        public Builder user(User user)              { this.user = user; return this; }
        public Builder token(String token)          { this.token = token; return this; }
        public Builder expiry(LocalDateTime expiry) { this.expiry = expiry; return this; }
        public Builder isRevoked(Boolean isRevoked) { this.isRevoked = isRevoked; return this; }

        public RefreshToken build() {
            return new RefreshToken(id, user, token, expiry, isRevoked);
        }
    }
}