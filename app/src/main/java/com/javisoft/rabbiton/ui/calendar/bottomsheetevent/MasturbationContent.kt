package com.javisoft.rabbiton.ui.calendar.bottomsheetevent

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.javisoft.rabbiton.data.masturbation.MasturbationDao
import com.javisoft.rabbiton.data.masturbation.toEntity
import com.javisoft.rabbiton.model.AdditionalItem
import com.javisoft.rabbiton.model.Masturbation
import com.javisoft.rabbiton.ui.components.FormSubtitle
import com.javisoft.rabbiton.ui.components.FormTitle
import com.javisoft.rabbiton.ui.components.TitleDivider
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.LocalTime
import kotlin.time.Duration.Companion.minutes

@Composable
fun MasturbationContent(
    selectedDate: LocalDate,
    masturbationDao: MasturbationDao,
    onSubmitComplete: () -> Unit
) {
    var selectedAdditionalItems by remember {
        mutableStateOf(setOf<AdditionalItem>())
    }
    val otherTextFieldState = rememberTextFieldState()
    var durationMinutes by remember { mutableIntStateOf(0) }

    val coroutineScope = rememberCoroutineScope()

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .verticalScroll(scrollState)
            .imePadding(),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.Start
    ) {
        FormTitle("Masturbation")
        EventFormDate(selectedDate)
        TitleDivider()
        Spacer(modifier = Modifier.padding(8.dp))

        FormSubtitle("Duration")
        DurationMinutesInput { minutes ->
            durationMinutes = minutes
        }
        Spacer(modifier = Modifier.padding(8.dp))

        FormSubtitle("Additional Items")
        AdditionalItems(
            selectedAdditionalItems = selectedAdditionalItems,
            onSelectionChanged = { updatedItems ->
                selectedAdditionalItems = updatedItems
            },
            otherTextFieldState = otherTextFieldState
        )
        Spacer(modifier = Modifier.padding(8.dp))

        val isValidDuration = durationMinutes in 5..90
        SubmitButton(
            onSubmit = {
                val otherDescription =
                    if (AdditionalItem.OTHER in selectedAdditionalItems) {
                        otherTextFieldState.text.toString().trim().takeIf { it.isNotBlank() }
                    } else {
                        null
                    }
                val event = Masturbation(
                    id = 0L,
                    date = selectedDate,
                    time = LocalTime.now(),
                    duration = durationMinutes.toLong().minutes,
                    additionalItems = selectedAdditionalItems,
                    otherItemDescription = otherDescription,
                    notes = null
                )
                coroutineScope.launch {
                    masturbationDao.insert(event.toEntity())
                    onSubmitComplete()
                }
            },
            enabled = isValidDuration
        )

    }
}

@Composable
fun DurationMinutesInput(
    onDurationChanged: (Int) -> Unit
) {
    var textState by remember { mutableStateOf("") }

    val isValidText = textState.toIntOrNull() != null && textState.toInt() in 5..90

    OutlinedTextField(
        isError = !isValidText,
        value = textState,
        onValueChange = { newValue ->
            if (newValue.isBlank()) {
                textState = ""
                onDurationChanged(0)
                return@OutlinedTextField
            }
            if (newValue.toIntOrNull() == null) {
                return@OutlinedTextField
            }
            if (newValue.toInt() <= 0) {
                textState = ""
                onDurationChanged(0)
                return@OutlinedTextField
            }
            val duration = newValue.toInt()
            textState = duration.toString()
            onDurationChanged(duration)
        },
        label = {
            if (isValidText) {
                Text("Duration (minutes)")
            } else {
                Text("Enter a duration between 5 and 90 minutes")
            }
        },
        singleLine = true,
        suffix = { Text("min") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.fillMaxWidth()
    )
}