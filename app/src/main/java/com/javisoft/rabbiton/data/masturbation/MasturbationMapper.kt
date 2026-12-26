package com.javisoft.rabbiton.data.masturbation

import com.javisoft.rabbiton.model.Masturbation

fun Masturbation.toEntity() = MasturbationEntity(
    id = id,
    date = date.toString(),
    time = time.toString(),
    durationMinutes = duration.inWholeMinutes,
    additionalItems = additionalItems.joinToString(",") { it.name },
    notes = notes,
    otherItemDescription = otherItemDescription
)
