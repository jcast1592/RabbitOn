package com.javisoft.rabbiton.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.javisoft.rabbiton.data.cruising.CruisingDao
import com.javisoft.rabbiton.data.cruising.CruisingEntity
import com.javisoft.rabbiton.data.masturbation.MasturbationDao
import com.javisoft.rabbiton.data.masturbation.MasturbationEntity

@Database(
    entities = [MasturbationEntity::class, CruisingEntity::class],
    version = 1,
    exportSchema = false
)
abstract class RabbitOnDatabase : RoomDatabase() {
    abstract fun masturbationDao(): MasturbationDao
    abstract fun cruisingDao(): CruisingDao

    companion object {
        @Volatile
        private var INSTANCE: RabbitOnDatabase? = null

        fun getDatabase(context: Context): RabbitOnDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    RabbitOnDatabase::class.java,
                    "rabbiton_database"
                ).build().also { INSTANCE = it }
            }
    }
}
