package com.javisoft.rabbiton.ui.calendar.bottomsheetevent

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import com.javisoft.rabbiton.model.Cruising
import com.javisoft.rabbiton.model.EventCreationType
import com.javisoft.rabbiton.model.Masturbation
import kotlinx.coroutines.launch
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModalBottomSheetEvent(
    selectedEventType: EventCreationType?,
    selectedDate: LocalDate,
    onSelectedEventTypeChanged: (EventCreationType?) -> Unit,
    onSaveMasturbation: suspend (Masturbation) -> Unit,
    onSaveCruising: suspend (Cruising) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    val onSubmitComplete: () -> Unit = {
        scope.launch {
            sheetState.hide()
            onSelectedEventTypeChanged(null)
        }
    }

    selectedEventType?.let { eventType ->
        ModalBottomSheet(
            onDismissRequest = {
                onSelectedEventTypeChanged(null)
            },
            sheetState = sheetState
        ) {
            when (eventType) {
                EventCreationType.SEXUAL_INTERCOURSE -> {
                    SexualIntercourseContent(selectedDate)
                }

                EventCreationType.CRUISING -> {
                    CruisingContent(
                        selectedDate = selectedDate,
                        onSaveCruising = onSaveCruising,
                        onSubmitComplete = onSubmitComplete
                    )
                }

                EventCreationType.MASTURBATION -> {
                    MasturbationContent(
                        selectedDate = selectedDate,
                        onSaveMasturbation = onSaveMasturbation,
                        onSubmitComplete = onSubmitComplete
                    )
                }
            }
        }
    }
}
