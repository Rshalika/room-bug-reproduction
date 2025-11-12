package com.example.repro1

import android.app.Activity
import android.os.Bundle
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.RoomDatabase

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }
}

@Entity
data class User(@PrimaryKey val id: Int, val name: String, val email: String?)

@Dao
interface UserDao {
    // No methods needed for this repro
}

@Database(entities = [User::class], version = 2, exportSchema = true)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}
