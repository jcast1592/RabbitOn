package com.javisoft.rabbiton.ui.calendar.bottomsheetevent

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.javisoft.rabbiton.model.AdditionalItem
import com.javisoft.rabbiton.model.ProtectionType
import com.javisoft.rabbiton.model.SexualPractice
import com.javisoft.rabbiton.model.getName
import com.javisoft.rabbiton.ui.components.FormChip
import com.javisoft.rabbiton.ui.components.OtherOptionField
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import androidx.compose.ui.platform.LocalLocale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign


@Composable
fun EventFormDate(selectedDate: LocalDate) {
    val formattedDate = selectedDate.format(
        DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM)
            .withLocale(LocalLocale.current.platformLocale)
    )
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Selected date: ",
            style = MaterialTheme.typography.titleSmall,
            textAlign = TextAlign.End,
            modifier = Modifier
                .padding(vertical = 4.dp)
        )
        Text(
            text = formattedDate,
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.End,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(vertical = 4.dp)
        )
    }
}

@Composable
fun SexualPractices() {
    var selectedPractices by remember { mutableStateOf(setOf<SexualPractice>()) }
    val otherTextFieldState = rememberTextFieldState()
    val otherSelected = SexualPractice.OTHER in selectedPractices

    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        SexualPractice.entries.forEach { practice ->
            val isPracticeSelected: Boolean = practice in selectedPractices
            FormChip(
                chipSelected = isPracticeSelected,
                chipText = practice.getName(),
                selectedChanged = {
                    selectedPractices = if (isPracticeSelected) {
                        selectedPractices - practice
                    } else {
                        selectedPractices + practice
                    }
                }
            )
        }
        OtherOptionField(
            otherTextFieldState = otherTextFieldState,
            isOtherSelected = otherSelected,
            otherTextFieldMessage = "Which other practice?"
        )
    }
}


@Composable
fun SexualProtections() {
    var selectedProtections by remember { mutableStateOf(setOf<ProtectionType>()) }

    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ProtectionType.entries.forEach { protectionType ->
            val isProtectionSelected: Boolean = protectionType in selectedProtections
            FormChip(
                chipSelected = isProtectionSelected,
                chipText = protectionType.getName(),
                selectedChanged = {
                    selectedProtections = if (isProtectionSelected) {
                        selectedProtections - protectionType
                    } else {
                        selectedProtections + protectionType
                    }
                }
            )
        }
    }
}


@Composable
fun Participants() {

    val radioOptions = listOf(
        "1 Participant",
        "Two Participants",
        "Three to Five Participants",
        "More than Five Participants"
    )

    val (selectedOption, onOptionSelected) = remember { mutableStateOf(radioOptions[0]) }

    radioOptions.forEach { text ->
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .selectable(
                    selected = (text == selectedOption),
                    onClick = { onOptionSelected(text) },
                    role = Role.RadioButton
                )
                .padding(vertical = 12.dp, horizontal = 4.dp),
        ) {
            RadioButton(
                selected = (text == selectedOption),
                onClick = null
            )
            Text(
                text = text,
                modifier = Modifier
                    .padding(start = 8.dp)
                    .align(Alignment.CenterVertically)
            )
        }
    }
}

@Composable
fun SubmitButton(onSubmit: () -> Unit, enabled: Boolean = false) {
    Button(
        modifier = Modifier.fillMaxWidth(),
        enabled = enabled,
        onClick = onSubmit
    ) {
        Text("Submit")
    }
}

@Composable
fun AdditionalItems(
    selectedAdditionalItems: Set<AdditionalItem>,
    onSelectionChanged: (Set<AdditionalItem>) -> Unit,
    otherTextFieldState: TextFieldState
) {
    val otherSelected = AdditionalItem.OTHER in selectedAdditionalItems

    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        AdditionalItem.entries.forEach { additionalItem ->
            val isAdditionalItemSelected: Boolean = additionalItem in selectedAdditionalItems
            FormChip(
                chipSelected = isAdditionalItemSelected,
                chipText = additionalItem.getName(),
                selectedChanged = {
                    val updatedItems = if (isAdditionalItemSelected) {
                        selectedAdditionalItems - additionalItem
                    } else {
                        selectedAdditionalItems + additionalItem
                    }
                    onSelectionChanged(updatedItems)
                }
            )
        }
        OtherOptionField(
            otherTextFieldState = otherTextFieldState,
            isOtherSelected = otherSelected,
            otherTextFieldMessage = "Which other item?"
        )
    }
}
