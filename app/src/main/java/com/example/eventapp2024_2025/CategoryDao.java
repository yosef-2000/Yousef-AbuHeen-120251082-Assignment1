package com.example.eventapp2024_2025;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface CategoryDao {
    @Insert
    void insertCategory(Category category);

    @Update
    void updateCategory(Category category);

    @Delete
    void deleteCategory(Category category);

    @Query("SELECT * FROM CATEGORY")
    LiveData<List<Category>> getAllCategories();

    @Query("SELECT * FROM category WHERE categoryId = :categoryId")
    LiveData<Category> getCategoryByCategoryId(int categoryId);

}
