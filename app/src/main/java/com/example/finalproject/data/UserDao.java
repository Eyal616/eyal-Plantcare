package com.example.finalproject.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

@Dao
public interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertUser(UserEntity user);

    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    UserEntity getUserByEmail(String email);

    @Query("SELECT * FROM users WHERE email = :email OR fullName = :fullName LIMIT 1")
    UserEntity getUserByEmailOrName(String email, String fullName);

    @Query("SELECT * FROM users WHERE userId = :userId LIMIT 1")
    LiveData<UserEntity> getUserById(long userId);
}
