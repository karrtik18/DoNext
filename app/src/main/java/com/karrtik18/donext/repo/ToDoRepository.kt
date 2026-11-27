package com.karrtik18.donext.repo

import android.content.Context
import androidx.lifecycle.LiveData
import com.karrtik18.donext.models.ToDoData
import com.karrtik18.donext.todoRoom.ToDoDatabase

class ToDoRepository {

        private var instance : ToDoDatabase?=null

        private fun getDataBase(context: Context) : ToDoDatabase? {
            instance = ToDoDatabase.initialiseDatabase(context)
            return instance
        }

        suspend fun insertData(toDoData: ToDoData, context: Context) {
            instance = getDataBase(context)
            instance?.getAccess()?.insertData(toDoData)
        }

        suspend fun updateData(context: Context, toDoData: ToDoData)  {
            instance = getDataBase(context)
            instance?.getAccess()?.updateData(toDoData)
        }

        suspend fun deleteData(toDoData: ToDoData, context: Context) {
            instance = getDataBase(context)
            instance?.getAccess()?.deleteData(toDoData)
        }

        fun getData(context: Context) : LiveData<List<ToDoData>>? {
            instance = getDataBase(context)
            return instance?.getAccess()?.getData()
        }

}