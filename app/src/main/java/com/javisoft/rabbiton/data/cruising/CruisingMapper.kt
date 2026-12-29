package com.javisoft.rabbiton.data.cruising

import com.javisoft.rabbiton.model.Cruising

fun Cruising.toEntity() = CruisingEntity(
    id = id,
    date = date.toString(),
    time = time.toString(),
    sexualPractice = sexualPractice.joinToString(",") { it.name },
    protectionType = protectionType.joinToString(",") { it.name },
    cruisingPlace = cruisingPlace.joinToString(",") { it.name },
    participantCount = participantCount,
    notes = notes,
    otherPracticeDescription = otherPracticeDescription,
    otherPlacesDescription = otherPlacesDescription
)
