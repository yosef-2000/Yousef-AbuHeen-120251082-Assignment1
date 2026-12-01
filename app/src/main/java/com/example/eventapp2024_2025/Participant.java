package com.example.eventapp2024_2025;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(foreignKeys = {
        @ForeignKey(
                entity = User.class,
                parentColumns = {"userId"},
                childColumns = {"userId"}),
        @ForeignKey(
                entity = Event.class,
                parentColumns = {"eventId"},
                childColumns = {"eventId"})
})
public class Participant {
    private int userId;
    private int eventId;
    @PrimaryKey(autoGenerate = true)
    private int ticketId;

    public Participant(int eventId, int ticketId) {
        this.eventId = eventId;
        this.ticketId = ticketId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getEventId() {
        return eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    public int getTicketId() {
        return ticketId;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }
}
