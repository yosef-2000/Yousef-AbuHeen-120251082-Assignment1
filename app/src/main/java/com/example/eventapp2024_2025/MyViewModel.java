package com.example.eventapp2024_2025;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

public class MyViewModel extends AndroidViewModel {

    MyRepository repository;

    public MyViewModel(@NonNull Application application) {
        super(application);
        repository = new MyRepository(application);
    }
    void insertUser(User user) {
        repository.insertUser(user);
    }

    void updateUser(User user) {
        repository.updateUser(user);

    }

    void deleteUser(User user) {
        repository.deleteUser(user);

    }

    LiveData<List<User>> getAllUser() {
        return repository.getAllUser();
    }

    LiveData<User> getUserByEmailAndPassword(String email, String password) {
        return repository.getUserByEmailAndPassword(email, password);
    }

    LiveData<User> getUserByUserId(int userId) {
        return repository.getUserByUserId(userId);
    }

    void insertCategory(Category category) {
        repository.insertCategory(category);

    }

    void updateCategory(Category category) {
        repository.updateCategory(category);

    }

    void deleteCategory(Category category) {
        repository.deleteCategory(category);

    }

    LiveData<List<Category>> getAllCategories() {
        return repository.getAllCategories();
    }

    LiveData<Category> getCategoryByCategoryId(int categoryId) {
        return repository.getCategoryByCategoryId(categoryId);
    }

    void insertEvent(Event event) {
        repository.insertEvent(event);

    }

    void updateEvent(Event event) {
        EventDatabase.databaseWriteExecutor.execute(() -> {
            repository.updateEvent(event);
        });
    }

    void deleteEvent(Event event) {
        repository.deleteEvent(event);

    }

    LiveData<List<Event>> getAllEvent() {
        return repository.getAllEvent();
    }

    LiveData<Event> getEventByEventId(int eventId) {
        return repository.getEventByEventId(eventId);
    }

    LiveData<List<Event>> getEventsByCategoryId(int categoryId) {
        return repository.getEventsByCategoryId(categoryId);
    }

    LiveData<List<Event>> getEventsByUserId(int userId) {
        return repository.getEventsByUserId(userId);
    }

    void participateToEvent(Participant participant) {
       repository.participateToEvent(participant);
    }

    void withdrawFromEvent(Participant participant) {
        repository.withdrawFromEvent(participant);

    }

    LiveData<List<Participant>> getAllParticipants() {
        return repository.getAllParticipants();
    }

    LiveData<List<Participant>> getAllParticipantsByEventId(int eventId) {
        return repository.getAllParticipantsByEventId(eventId);
    }

    LiveData<List<Participant>> getAllParticipantsByUserId(int userId) {
        return repository.getAllParticipantsByUserId(userId);
    }
    LiveData<User> getUserByEmail(String email) {
        return repository.getUserByEmail(email);
    }
}
