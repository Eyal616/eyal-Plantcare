package com.example.finalproject.data;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "users")
public class UserEntity {
    @PrimaryKey(autoGenerate = true)
    private long userId;
    
    @NonNull
    private String fullName;
    
    @NonNull
    private String email;
    
    @NonNull
    private String passwordHash;

    public UserEntity(@NonNull String fullName, @NonNull String email, @NonNull String passwordHash) {
        this.fullName = fullName;
        this.email = email;
        this.passwordHash = passwordHash;
    }

    public long getUserId() { return userId; }
    public void setUserId(long userId) { this.userId = userId; }

    @NonNull
    public String getFullName() { return fullName; }
    public void setFullName(@NonNull String fullName) { this.fullName = fullName; }

    @NonNull
    public String getEmail() { return email; }
    public void setEmail(@NonNull String email) { this.email = email; }

    @NonNull
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(@NonNull String passwordHash) { this.passwordHash = passwordHash; }
}
