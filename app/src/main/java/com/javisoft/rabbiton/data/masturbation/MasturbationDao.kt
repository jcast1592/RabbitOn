package com.javisoft.rabbiton.data.masturbation

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface MasturbationDao {
    @Insert
    suspend fun insert(masturbation: MasturbationEntity)

    @Query("SELECT * FROM masturbations WHERE date = :date ORDER BY time")
    suspend fun getMasturbationsByDate(date: String): List<MasturbationEntity>
}
