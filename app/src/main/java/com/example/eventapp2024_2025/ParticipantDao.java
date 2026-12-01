package com.example.eventapp2024_2025;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface ParticipantDao {
    @Insert
    void participateToEvent(Participant participant);

    @Delete
    void withdrawFromEvent(Participant participant);

    @Query("SELECT * FROM Participant")
    LiveData<List<Participant>> getAllParticipants();

    @Query("SELECT * FROM Participant WHERE eventId = :eventId")
    LiveData<List<Participant>> getAllParticipantsByEventId(int eventId);

    @Query("SELECT * FROM Participant WHERE userId = :userId")
    LiveData<List<Participant>> getAllParticipantsByUserId(int userId);
}
