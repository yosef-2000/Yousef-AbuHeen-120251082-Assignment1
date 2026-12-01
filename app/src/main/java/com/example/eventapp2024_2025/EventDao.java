package com.example.eventapp2024_2025;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface EventDao {
    @Insert
    void insertEvent(Event event);
    @Update
    void updateEvent(Event event);

    @Delete
    void deleteEvent(Event event);

    @Query("SELECT * FROM event")
    LiveData<List<Event>> getAllEvent();

    @Query("SELECT * FROM event WHERE eventId = :eventId")
    LiveData<Event> getEventByEventId(int eventId);

    @Query("SELECT * FROM event WHERE eventCategory = :categoryId")
    LiveData<List<Event>> getEventsByCategoryId(int categoryId);

    @Query("SELECT * FROM event WHERE eventOrganizer = :userId")
    LiveData<List<Event>> getEventsByUserId(int userId);
    }
