package com.javisoft.rabbiton.ui.calendar.bottomsheetevent

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.javisoft.rabbiton.model.Cruising
import com.javisoft.rabbiton.model.CruisingPlace
import com.javisoft.rabbiton.model.ProtectionType
import com.javisoft.rabbiton.model.SexualPractice
import com.javisoft.rabbiton.model.getName
import com.javisoft.rabbiton.ui.components.FormChip
import com.javisoft.rabbiton.ui.components.FormSubtitle
import com.javisoft.rabbiton.ui.components.FormTitle
import com.javisoft.rabbiton.ui.components.OtherOptionField
import com.javisoft.rabbiton.ui.components.TitleDivider
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.LocalTime

@Composable
fun CruisingContent(
    selectedDate: LocalDate,
    onSaveCruising: suspend (Cruising) -> Unit,
    onSubmitComplete: () -> Unit
) {
    var selectedSexualPractices by remember { mutableStateOf(setOf<SexualPractice>()) }
    var selectedProtections by remember { mutableStateOf(setOf<ProtectionType>()) }
    var selectedCruisingPlaces by remember { mutableStateOf(setOf<CruisingPlace>()) }
    var selectedParticipants by remember { mutableIntStateOf(1) }

    val otherSexualPracticeTextFieldState = rememberTextFieldState()
    val otherCruisingPlaceTextFieldState = rememberTextFieldState()
    val scrollState = rememberScrollState()
    val coroutineScope = rememberCoroutineScope()
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .verticalScroll(scrollState)
            .imePadding(),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.Start
    ) {
        FormTitle("Cruising")
        EventFormDate(selectedDate)
        TitleDivider()
        Spacer(modifier = Modifier.padding(8.dp))

        FormSubtitle("Practices")
        SexualPractices(
            selectedSexualPractices = selectedSexualPractices,
            onSelectionChanged = { updatedItems ->
                selectedSexualPractices = updatedItems
            },
            otherSexualPracticesTextFieldState = otherSexualPracticeTextFieldState
        )
        Spacer(modifier = Modifier.padding(8.dp))

        FormSubtitle("Protections")
        SexualProtections(
            selectedProtections = selectedProtections,
            onSelectionChanged = { updatedItems ->
                selectedProtections = updatedItems
            }
        )
        Spacer(modifier = Modifier.padding(8.dp))

        FormSubtitle("Places")
        CruisingPlaces(
            selectedCruisingPlaces = selectedCruisingPlaces,
            onSelectionChanged = { updatedItems ->
                selectedCruisingPlaces = updatedItems
            },
            otherCruisingPlaceTextFieldState = otherCruisingPlaceTextFieldState
        )
        Spacer(modifier = Modifier.padding(8.dp))

        FormSubtitle("Participants")
        Participants(
            onSelectionChanged = { updatedParticipants ->
                selectedParticipants = updatedParticipants
            }
        )
        Spacer(modifier = Modifier.padding(8.dp))

        SubmitButton(
            onSubmit = {
                val otherPracticeDescription =
                    if (SexualPractice.OTHER in selectedSexualPractices) {
                        otherSexualPracticeTextFieldState.text.toString().trim().takeIf { it.isNotBlank() }
                    } else {
                        null
                    }
                val otherPlacesDescription =
                    if (CruisingPlace.OTHER in selectedCruisingPlaces) {
                        otherCruisingPlaceTextFieldState.text.toString().trim().takeIf { it.isNotBlank() }
                    } else {
                        null
                    }
                val event = Cruising(
                    id = 0L,
                    date = selectedDate,
                    time = LocalTime.now(),
                    sexualPractice = selectedSexualPractices,
                    protectionType = selectedProtections,
                    cruisingPlace = selectedCruisingPlaces,
                    participantCount = selectedParticipants,
                    otherPracticeDescription = otherPracticeDescription,
                    otherPlacesDescription = otherPlacesDescription,
                    notes = null
                )
                coroutineScope.launch {
                    onSaveCruising(event)
                    onSubmitComplete()
                }
            },
            true
        )

        Spacer(modifier = Modifier.padding(8.dp))
    }
}

@Composable
fun CruisingPlaces(
    selectedCruisingPlaces: Set<CruisingPlace>,
    onSelectionChanged: (Set<CruisingPlace>) -> Unit,
    otherCruisingPlaceTextFieldState: TextFieldState
) {
    val otherSelected = CruisingPlace.OTHER in selectedCruisingPlaces

    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        CruisingPlace.entries.forEach { place ->
            val isPlaceSelected: Boolean = place in selectedCruisingPlaces
            FormChip(
                chipSelected = isPlaceSelected,
                chipText = place.getName(),
                selectedChanged = {
                    val updatedItems = if (isPlaceSelected) {
                        selectedCruisingPlaces - place
                    } else {
                        selectedCruisingPlaces + place
                    }
                    onSelectionChanged(updatedItems)
                }
            )
        }

        OtherOptionField(
            otherTextFieldState = otherCruisingPlaceTextFieldState,
            isOtherSelected = otherSelected,
            otherTextFieldMessage = "Which other place?"
        )

    }
}
