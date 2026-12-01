package com.example.eventapp2024_2025;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface UserDao {
    @Insert
    void insertUser(User user);

    @Update
    void updateUser(User user);

    @Delete
    void deleteUser(User user);

    @Query("SELECT * FROM user")
    LiveData<List<User>> getAllUser();

    @Query("SELECT * FROM user WHERE email = :email AND password = :password")
    LiveData<User> getUserByEmailAndPassword(String email, String password);

    @Query("SELECT * FROM user WHERE email = :email")
    LiveData<User> getUserByEmail(String email);

    @Query("SELECT * FROM user WHERE userId = :userId")
    LiveData<User> getUserByUserId(int userId);


}
