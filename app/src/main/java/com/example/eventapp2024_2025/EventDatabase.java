package com.example.eventapp2024_2025;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(
        entities = {User.class, Category.class, Event.class, Participant.class},
        version = 1,
        exportSchema = false
)
@TypeConverters({converter.class})
public abstract class EventDatabase extends RoomDatabase {

    public abstract UserDao userDao();

    public abstract CategoryDao categoryDao();

    public abstract EventDao eventDao();

    public abstract ParticipantDao participantDao();


    private static volatile EventDatabase INSTANCE;

    private static final int NUMBER_OF_THREADS = 4;

    static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);


    static EventDatabase getDatabase(final Context context) {

        if (INSTANCE == null) {

            synchronized (EventDatabase.class) {

                if (INSTANCE == null) {

                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    EventDatabase.class,
                                    "event_database")
                            .build();
                }
            }
        }

        return INSTANCE;
    }
}