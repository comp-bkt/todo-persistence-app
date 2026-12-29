package com.example.todopersistanceapp.database

import androidx.lifecycle.LiveData
import androidx.room.*


@Dao
interface TodoDao {
    @Query("SELECT * FROM todo")
    fun getAll(): LiveData<List<Todo>>

    @Query("SELECT * FROM todo WHERE UUID=:id")
    fun getTodoFor(id: String) : LiveData<Todo>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(todo: Todo)

    @Update
    suspend fun updateTodo(todo: Todo)

    @Delete
    suspend fun delete(todo: Todo)
}