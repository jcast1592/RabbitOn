package com.javisoft.rabbiton.data.masturbation

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "masturbations")
data class MasturbationEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val date: String,
    val time: String,
    val durationMinutes: Long,
    val additionalItems: String,
    val notes: String?,
    val otherItemDescription: String? = null
)
