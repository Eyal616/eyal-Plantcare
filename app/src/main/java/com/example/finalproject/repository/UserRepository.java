package com.example.finalproject.repository;

import android.app.Application;

import com.example.finalproject.data.PlantDatabase;
import com.example.finalproject.data.UserDao;
import com.example.finalproject.data.UserEntity;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class UserRepository {
    private final UserDao userDao;
    private final ExecutorService executorService;

    public UserRepository(Application application) {
        PlantDatabase database = PlantDatabase.getInstance(application);
        userDao = database.userDao();
        executorService = Executors.newSingleThreadExecutor();
    }

    public void registerUser(UserEntity user, OnUserRegisteredCallback callback) {
        executorService.execute(() -> {
            UserEntity existing = userDao.getUserByEmailOrName(user.getEmail(), user.getFullName());
            if (existing != null) {
                if (callback != null) callback.onError("An account with this email or name already exists");
            } else {
                long id = userDao.insertUser(user);
                user.setUserId(id);
                if (callback != null) callback.onSuccess(user);
            }
        });
    }

    public void loginUser(String email, String password, OnUserLoginCallback callback) {
        executorService.execute(() -> {
            UserEntity user = userDao.getUserByEmail(email);
            if (user == null) {
                if (callback != null) callback.onError("User not found");
            } else if (!user.getPasswordHash().equals(password)) {
                if (callback != null) callback.onError("Invalid password");
            } else {
                if (callback != null) callback.onSuccess(user);
            }
        });
    }

    public interface OnUserRegisteredCallback {
        void onSuccess(UserEntity user);
        void onError(String error);
    }

    public interface OnUserLoginCallback {
        void onSuccess(UserEntity user);
        void onError(String error);
    }
}
