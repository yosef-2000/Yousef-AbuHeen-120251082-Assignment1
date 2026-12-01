package com.example.eventapp2024_2025;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;

public class MyRepository {
    UserDao userDao;

    CategoryDao categoryDao;

    EventDao eventDao;

    ParticipantDao participantDao;

    public MyRepository(Application application) {
        EventDatabase dp = EventDatabase.getDatabase(application);
        userDao = dp.userDao();
        categoryDao = dp.categoryDao();
        eventDao = dp.eventDao();
        participantDao = dp.participantDao();
    }

    void insertUser(User user) {
        EventDatabase.databaseWriteExecutor.execute(() -> {
            userDao.insertUser(user);
        });
    }

    void updateUser(User user) {
        EventDatabase.databaseWriteExecutor.execute(() -> {
            userDao.updateUser(user);
        });
    }

    void deleteUser(User user) {
        EventDatabase.databaseWriteExecutor.execute(() -> {
            userDao.deleteUser(user);
        });
    }

    LiveData<List<User>> getAllUser() {
        return userDao.getAllUser();
    }

    LiveData<User> getUserByEmailAndPassword(String email, String password) {
        return userDao.getUserByEmailAndPassword(email, password);
    }

    LiveData<User> getUserByUserId(int userId) {
        return userDao.getUserByUserId(userId);
    }

    void insertCategory(Category category) {
        EventDatabase.databaseWriteExecutor.execute(() -> {
            categoryDao.insertCategory(category);
        });
    }

    void updateCategory(Category category) {
        EventDatabase.databaseWriteExecutor.execute(() -> {
            categoryDao.updateCategory(category);
        });
    }

    void deleteCategory(Category category) {
        EventDatabase.databaseWriteExecutor.execute(() -> {
            categoryDao.deleteCategory(category);
        });
    }

    LiveData<List<Category>> getAllCategories() {
        return categoryDao.getAllCategories();
    }

    LiveData<Category> getCategoryByCategoryId(int categoryId) {
        return categoryDao.getCategoryByCategoryId(categoryId);
    }

    void insertEvent(Event event) {
        EventDatabase.databaseWriteExecutor.execute(() -> {
            eventDao.insertEvent(event);
        });
    }

    void updateEvent(Event event) {
        EventDatabase.databaseWriteExecutor.execute(() -> {
            eventDao.updateEvent(event);
        });
    }

    void deleteEvent(Event event) {
        EventDatabase.databaseWriteExecutor.execute(() -> {
            eventDao.deleteEvent(event);
        });
    }

    LiveData<List<Event>> getAllEvent() {
        return eventDao.getAllEvent();
    }

    LiveData<Event> getEventByEventId(int eventId) {
        return eventDao.getEventByEventId(eventId);
    }

    LiveData<List<Event>> getEventsByCategoryId(int categoryId) {
        return eventDao.getEventsByCategoryId(categoryId);
    }

    LiveData<List<Event>> getEventsByUserId(int userId) {
        return eventDao.getEventsByUserId(userId);
    }

    void participateToEvent(Participant participant) {
        EventDatabase.databaseWriteExecutor.execute(() -> {
            participantDao.participateToEvent(participant);
        });
    }

    void withdrawFromEvent(Participant participant) {
        EventDatabase.databaseWriteExecutor.execute(() -> {
            participantDao.withdrawFromEvent(participant);
        });
    }

    LiveData<List<Participant>> getAllParticipants() {
        return participantDao.getAllParticipants();
    }

    LiveData<List<Participant>> getAllParticipantsByEventId(int eventId) {
        return participantDao.getAllParticipantsByEventId(eventId);
    }

    LiveData<List<Participant>> getAllParticipantsByUserId(int userId) {
        return participantDao.getAllParticipantsByUserId(userId);
    }


    LiveData<User> getUserByEmail(String email) {
        return userDao.getUserByEmail(email);
    }
}
