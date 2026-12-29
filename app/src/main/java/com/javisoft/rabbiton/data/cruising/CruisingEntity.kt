package com.javisoft.rabbiton.data.cruising

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cruisings")
data class CruisingEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val date: String,
    val time: String,
    val sexualPractice: String,
    val protectionType: String,
    val cruisingPlace: String,
    val participantCount: Int,
    val otherPracticeDescription: String? = null,
    val otherPlacesDescription: String? = null,
    val notes: String?,
)
