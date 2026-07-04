package com.example.wemensafetyapp.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Update
import androidx.room.Delete

import androidx.room.*
import androidx.room.OnConflictStrategy
import com.example.wemensafetyapp.data.entities.EmergencyContact

@Dao
interface ContactDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(contact: EmergencyContact)

    @Update
    suspend fun update(contact: EmergencyContact)

    @Delete
    suspend fun delete(contact: EmergencyContact)

    @Query("SELECT * FROM contacts")
    suspend fun getAllContacts(): List<EmergencyContact>
}