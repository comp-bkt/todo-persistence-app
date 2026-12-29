package com.example.todopersistanceapp.ui

import android.app.Application
import androidx.lifecycle.LiveData
import com.example.todopersistanceapp.database.AppDatabase
import com.example.todopersistanceapp.database.Todo
import com.example.todopersistanceapp.database.TodoDao
import java.util.UUID

public class TodoRepository private constructor (application: Application)  {

    private val mTodoDao: TodoDao?
    val todoList:  LiveData<List<Todo>>?

    init {
        val mDatabase: AppDatabase = AppDatabase.getInstance(application)
        mTodoDao = mDatabase.todoDao()
        todoList = getAll()
    }

    suspend fun updateTodo(todo: Todo?) {
        mTodoDao!!.updateTodo(todo!!)
    }

    fun getAll() : LiveData<List<Todo>> {
        return mTodoDao!!.getAll()
    }

    fun getTodo(id: UUID?): LiveData<Todo> {
        return mTodoDao!!.getTodoFor(id!!.toString())
    }

    suspend fun insert(todo: Todo) {
        mTodoDao!!.insert(todo)
    }

    companion object {

        private var sTodoModel: TodoRepository? = null

        operator fun get(application: Application): TodoRepository? {
            if (sTodoModel == null) {
                sTodoModel = TodoRepository(application = application)
            }
            return sTodoModel
        }
    }
}