package com.example.nova.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Chat
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.CleaningServices
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.MarkEmailRead
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.nova.R
import com.example.nova.data.NovaConstants
import com.example.nova.data.NovaContentRepository
import com.example.nova.ui.FeedbackTone
import com.example.nova.ui.NovaUiState
import com.example.nova.ui.components.NovaCard
import com.example.nova.ui.components.NovaIntents
import com.example.nova.ui.components.NovaSectionHeader
import com.example.nova.ui.theme.NovaBgDark
import com.example.nova.ui.theme.NovaBgSoft
import com.example.nova.ui.theme.NovaBlue
import com.example.nova.ui.theme.NovaBorderGreen
import com.example.nova.ui.theme.NovaBorderInput
import com.example.nova.ui.theme.NovaBorderSubtle
import com.example.nova.ui.theme.NovaBubbleBg
import com.example.nova.ui.theme.NovaBubbleText
import com.example.nova.ui.theme.NovaGreen
import com.example.nova.ui.theme.NovaGreenDark
import com.example.nova.ui.theme.NovaTextMain
import com.example.nova.ui.theme.NovaTextMuted
import com.example.nova.ui.theme.NovaWarn

@Composable
fun ContactScreen(
    uiState: NovaUiState,
    onMessageChanged: (String) -> Unit,
    onTemplateSelected: (String, String) -> Unit,
    onClearMessage: (String) -> Unit,
    onValidateAndGetMessage: (String) -> String?,
    onFeedback: (String, FeedbackTone) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val templateAddedMsg = stringResource(R.string.contact_template_added)
    val emptyWarningMsg = stringResource(R.string.contact_empty_warning)
    val clearedMsg = stringResource(R.string.contact_cleared)
    val copiedMsg = stringResource(R.string.contact_copied)
    val waPreparedMsg = stringResource(R.string.contact_wa_prepared)
    val waMissingMsg = stringResource(R.string.contact_wa_missing)
    val emailPreparedMsg = stringResource(R.string.contact_email_prepared)
    val emailMissingMsg = stringResource(R.string.contact_email_missing)

    LazyColumn(
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 36.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxSize()
    ) {
        item(key = "contact_composer") {
            NovaCard(modifier = Modifier.widthIn(max = 720.dp)) {
                NovaSectionHeader(
                    title = stringResource(R.string.contact_title),
                    icon = Icons.Rounded.MarkEmailRead,
                    iconTint = NovaGreen
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = stringResource(R.string.contact_subtitle),
                    style = MaterialTheme.typography.bodyMedium,
                    color = NovaTextMuted
                )
                Spacer(modifier = Modifier.height(14.dp))

                // Quick Template Chips
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    NovaContentRepository.contactTemplates.forEach { template ->
                        SuggestionChip(
                            onClick = {
                                onTemplateSelected(template.templateText, templateAddedMsg)
                            },
                            label = {
                                Text(
                                    text = template.label,
                                    style = MaterialTheme.typography.labelMedium
                                )
                            },
                            colors = SuggestionChipDefaults.suggestionChipColors(
                                containerColor = NovaBgSoft,
                                labelColor = NovaTextMain
                            ),
                            border = BorderStroke(1.dp, NovaBorderInput),
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("template_chip_${template.id}")
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = stringResource(R.string.contact_input_label),
                    style = MaterialTheme.typography.labelLarge,
                    color = NovaTextMain
                )
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                    value = uiState.contactMessage,
                    onValueChange = onMessageChanged,
                    placeholder = {
                        Text(
                            text = stringResource(R.string.contact_input_placeholder),
                            style = MaterialTheme.typography.bodyMedium,
                            color = NovaTextMuted
                        )
                    },
                    minLines = 4,
                    maxLines = 8,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = NovaBgDark,
                        unfocusedContainerColor = NovaBgDark,
                        focusedBorderColor = NovaBlue,
                        unfocusedBorderColor = NovaBorderInput,
                        focusedTextColor = NovaTextMain,
                        unfocusedTextColor = NovaTextMain,
                        cursorColor = NovaBlue
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("contact_message_input")
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = stringResource(R.string.contact_char_count, uiState.contactMessage.length),
                    style = MaterialTheme.typography.bodySmall,
                    color = NovaTextMuted
                )

                Spacer(modifier = Modifier.height(14.dp))
                // Live Chat Preview Bubble
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color.Transparent,
                    border = BorderStroke(1.dp, NovaGreen.copy(alpha = 0.35f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(
                                        NovaBlue.copy(alpha = 0.12f),
                                        NovaGreen.copy(alpha = 0.12f)
                                    )
                                )
                            )
                            .padding(14.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.Chat,
                                contentDescription = null,
                                tint = NovaBlue,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = stringResource(R.string.contact_preview_label),
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = NovaBlue
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Surface(
                            shape = RoundedCornerShape(
                                topStart = 14.dp,
                                topEnd = 14.dp,
                                bottomEnd = 4.dp,
                                bottomStart = 14.dp
                            ),
                            color = NovaBubbleBg,
                            border = BorderStroke(1.dp, NovaBorderGreen),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = uiState.liveBubblePreview
                                    ?: stringResource(R.string.contact_preview_empty),
                                style = MaterialTheme.typography.bodyMedium,
                                color = NovaBubbleText,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                // Primary Green Send Actions
                Button(
                    onClick = {
                        val message = onValidateAndGetMessage(emptyWarningMsg) ?: return@Button
                        val opened = NovaIntents.openWhatsApp(context, message)
                        if (opened) {
                            onFeedback(waPreparedMsg, FeedbackTone.SUCCESS)
                        } else {
                            onFeedback(waMissingMsg, FeedbackTone.WARNING)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NovaGreen,
                        contentColor = NovaGreenDark
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 50.dp)
                        .testTag("send_whatsapp_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.Send,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = stringResource(R.string.contact_send_whatsapp),
                        style = MaterialTheme.typography.labelLarge
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                Button(
                    onClick = {
                        val message = onValidateAndGetMessage(emptyWarningMsg) ?: return@Button
                        val opened = NovaIntents.openEmail(
                            context = context,
                            subject = NovaConstants.EMAIL_SUBJECT_CONTACT,
                            body = message
                        )
                        if (opened) {
                            onFeedback(emailPreparedMsg, FeedbackTone.SUCCESS)
                        } else {
                            onFeedback(emailMissingMsg, FeedbackTone.WARNING)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NovaGreen,
                        contentColor = NovaGreenDark
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 50.dp)
                        .testTag("send_email_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Email,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = stringResource(R.string.contact_send_email),
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))
                // Secondary Copy & Clear Actions
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            val message = onValidateAndGetMessage(emptyWarningMsg) ?: return@OutlinedButton
                            NovaIntents.copyToClipboard(context, "Nova Mesaj", message)
                            onFeedback(copiedMsg, FeedbackTone.SUCCESS)
                        },
                        border = BorderStroke(1.dp, NovaBorderSubtle),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = NovaBgSoft,
                            contentColor = NovaTextMain
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("copy_message_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ContentCopy,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.contact_copy),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    OutlinedButton(
                        onClick = { onClearMessage(clearedMsg) },
                        border = BorderStroke(1.dp, NovaBorderSubtle),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = NovaBgSoft,
                            contentColor = NovaTextMain
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("clear_message_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CleaningServices,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.contact_clear),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                AnimatedVisibility(visible = uiState.contactFeedback != null) {
                    val feedback = uiState.contactFeedback
                    if (feedback != null) {
                        val toneColor = when (feedback.tone) {
                            FeedbackTone.SUCCESS -> NovaGreen
                            FeedbackTone.INFO -> NovaBlue
                            FeedbackTone.WARNING -> NovaWarn
                        }
                        Text(
                            text = feedback.message,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = toneColor,
                            modifier = Modifier.padding(top = 12.dp)
                        )
                    }
                }
            }
        }

        // Direct Contact Channels
        item(key = "direct_contact") {
            NovaCard(modifier = Modifier.widthIn(max = 720.dp)) {
                Text(
                    text = stringResource(R.string.contact_direct_title),
                    style = MaterialTheme.typography.titleMedium,
                    color = NovaBlue
                )
                Spacer(modifier = Modifier.height(12.dp))
                DirectContactRow(
                    icon = Icons.Rounded.Email,
                    label = stringResource(R.string.contact_direct_email_label),
                    value = NovaConstants.CONTACT_EMAIL,
                    onClick = {
                        NovaIntents.openEmail(context, NovaConstants.EMAIL_SUBJECT_CONTACT)
                    },
                    testTag = "direct_email_row"
                )
                Spacer(modifier = Modifier.height(10.dp))
                DirectContactRow(
                    icon = Icons.Rounded.Phone,
                    label = stringResource(R.string.contact_direct_phone_label),
                    value = NovaConstants.PHONE_DISPLAY,
                    onClick = { NovaIntents.openDialer(context) },
                    testTag = "direct_phone_row"
                )
                Spacer(modifier = Modifier.height(14.dp))
                HorizontalDivider(color = NovaBorderSubtle)
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = stringResource(R.string.contact_thanks),
                    style = MaterialTheme.typography.bodyMedium,
                    color = NovaTextMain
                )
            }
        }
    }
}

@Composable
private fun DirectContactRow(
    icon: ImageVector,
    label: String,
    value: String,
    onClick: () -> Unit,
    testTag: String
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = NovaBgSoft,
        border = BorderStroke(1.dp, NovaBorderSubtle),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .testTag(testTag)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(14.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = NovaBlue,
                modifier = Modifier.size(22.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.bodySmall,
                    color = NovaTextMuted
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = NovaBlue
                )
            }
        }
    }
}
