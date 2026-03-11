package s55_1234.t_08.mohamed_ayman.models;

import java.time.LocalDateTime;
import java.util.UUID;

public class User {

    private String id;
    private String username;
    private String email;
    private LocalDateTime createdAt;

    public User() {
        this.createdAt = LocalDateTime.now();
        this.id = UUID.randomUUID().toString();
    }

    public User(String id, String username, String email, LocalDateTime createdAt) {
        this.id = id;
        this.username = username;
        this.email = email;
        if (createdAt == null){
            this.createdAt = LocalDateTime.now();
        }
        else{
            this.createdAt = createdAt;
        }

    }

    public User(String username, String email, LocalDateTime createdAt) {
        this.username = username;
        this.email = email;
        if (createdAt == null){
            this.createdAt = LocalDateTime.now();
        }
        else{
            this.createdAt = createdAt;
        }
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
