package com.javisoft.rabbiton.ui.calendar.bottomsheetevent

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import com.javisoft.rabbiton.model.EventCreationType
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModalBottomSheetEvent(
    selectedEventType: EventCreationType?,
    selectedDate: LocalDate,
    onSelectedEventTypeChanged: (EventCreationType?) -> Unit
) {
    selectedEventType?.let { eventType ->
        ModalBottomSheet(
            onDismissRequest = {
                onSelectedEventTypeChanged(null)
            },
            sheetState = rememberModalBottomSheetState(
                skipPartiallyExpanded = true
            )
        ) {
            when (eventType) {
                EventCreationType.SEXUAL_INTERCOURSE -> {
                    SexualIntercourseContent(selectedDate)
                }

                EventCreationType.CRUISING -> {
                    CruisingContent(selectedDate)
                }

                EventCreationType.MASTURBATION -> {
                    MasturbationContent(selectedDate)
                }
            }
        }
    }
}
