package com.javisoft.rabbiton.data.cruising

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface CruisingDao {
    @Insert
    suspend fun insert(cruising: CruisingEntity)

    @Query("SELECT * FROM cruisings WHERE date = :date ORDER BY time")
    suspend fun getCruisingsByDate(date: String): List<CruisingEntity>
}
