package com.example.nova.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.HelpOutline
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.nova.R
import com.example.nova.data.FaqItem
import com.example.nova.data.NovaConstants
import com.example.nova.data.NovaContentRepository
import com.example.nova.ui.NovaUiState
import com.example.nova.ui.components.NovaBulletLine
import com.example.nova.ui.components.NovaCard
import com.example.nova.ui.components.NovaIntents
import com.example.nova.ui.components.NovaScrollTopFab
import com.example.nova.ui.components.NovaSectionHeader
import com.example.nova.ui.theme.NovaBgDark
import com.example.nova.ui.theme.NovaBgSoft
import com.example.nova.ui.theme.NovaBlue
import com.example.nova.ui.theme.NovaBlueDark
import com.example.nova.ui.theme.NovaBorderInput
import com.example.nova.ui.theme.NovaBorderSubtle
import com.example.nova.ui.theme.NovaGreen
import com.example.nova.ui.theme.NovaTextMain
import com.example.nova.ui.theme.NovaTextMuted
import com.example.nova.ui.theme.NovaWarn
import com.example.nova.ui.theme.NovaWarnSoftBg
import kotlinx.coroutines.launch

@Composable
fun PrivacyScreen(
    uiState: NovaUiState,
    onConsentChanged: (Boolean) -> Unit,
    onFaqSearchChanged: (String) -> Unit,
    onToggleFaq: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    val showScrollTop by remember {
        derivedStateOf { listState.firstVisibleItemIndex > 0 || listState.firstVisibleItemScrollOffset > 400 }
    }

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            state = listState,
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize()
        ) {
            // FAQ Section with Live Search
            item(key = "faq") {
                NovaCard(modifier = Modifier.widthIn(max = 720.dp)) {
                    NovaSectionHeader(
                        title = stringResource(R.string.faq_title),
                        icon = Icons.Rounded.HelpOutline
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = uiState.faqSearchQuery,
                        onValueChange = onFaqSearchChanged,
                        placeholder = {
                            Text(
                                text = stringResource(R.string.faq_search_hint),
                                style = MaterialTheme.typography.bodyMedium,
                                color = NovaTextMuted
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.Search,
                                contentDescription = null,
                                tint = NovaBlue
                            )
                        },
                        trailingIcon = {
                            if (uiState.faqSearchQuery.isNotEmpty()) {
                                IconButton(
                                    onClick = { onFaqSearchChanged("") },
                                    modifier = Modifier.testTag("faq_clear_search_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Clear,
                                        contentDescription = stringResource(R.string.cd_clear_search),
                                        tint = NovaTextMuted
                                    )
                                }
                            }
                        },
                        singleLine = true,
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
                            .testTag("faq_search_input")
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    val faqs = uiState.filteredFaqs
                    if (faqs.isEmpty()) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = NovaWarnSoftBg,
                            border = BorderStroke(1.dp, NovaWarn.copy(alpha = 0.45f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = stringResource(R.string.faq_no_results),
                                style = MaterialTheme.typography.bodyMedium,
                                color = NovaWarn,
                                modifier = Modifier.padding(14.dp)
                            )
                        }
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            faqs.forEach { faq ->
                                FaqAccordionItem(
                                    faq = faq,
                                    expanded = faq.id in uiState.expandedFaqIds,
                                    onToggle = { onToggleFaq(faq.id) }
                                )
                            }
                        }
                        if (uiState.faqSearchQuery.isNotBlank()) {
                            Text(
                                text = stringResource(R.string.faq_results_count, faqs.size),
                                style = MaterialTheme.typography.labelLarge,
                                color = NovaGreen,
                                modifier = Modifier.padding(top = 10.dp)
                            )
                        }
                    }
                }
            }

            // KVKK Disclosure Card
            item(key = "kvkk") {
                NovaCard(modifier = Modifier.widthIn(max = 720.dp)) {
                    NovaSectionHeader(
                        title = stringResource(R.string.kvkk_title),
                        icon = Icons.Rounded.Description
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = stringResource(R.string.kvkk_controller_label),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = NovaTextMain
                        )
                        Text(
                            text = stringResource(R.string.kvkk_controller_value),
                            style = MaterialTheme.typography.bodyMedium,
                            color = NovaBlue
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.kvkk_intro),
                        style = MaterialTheme.typography.bodyMedium,
                        color = NovaTextMain
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    NovaContentRepository.kvkkDetails.forEach { detail ->
                        NovaBulletLine(
                            prefixBold = detail.label,
                            text = detail.value
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = stringResource(R.string.kvkk_rights_prefix),
                        style = MaterialTheme.typography.bodySmall,
                        color = NovaTextMuted
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedButton(
                        onClick = {
                            NovaIntents.openEmail(
                                context = context,
                                subject = "KVKK Başvurusu"
                            )
                        },
                        border = BorderStroke(1.dp, NovaBorderSubtle),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = NovaBlue),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("kvkk_email_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Email,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = NovaConstants.CONTACT_EMAIL,
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = NovaBgDark,
                        border = BorderStroke(1.dp, NovaBlue),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                        ) {
                            Checkbox(
                                checked = true,
                                onCheckedChange = null,
                                enabled = false,
                                colors = CheckboxDefaults.colors(
                                    disabledCheckedColor = NovaBlue.copy(alpha = 0.7f),
                                    checkmarkColor = NovaBlueDark
                                ),
                                modifier = Modifier.size(48.dp)
                            )
                            Text(
                                text = stringResource(R.string.kvkk_read_confirm),
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold,
                                color = NovaTextMain,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            // Explicit Consent Interactive Card (Persisted)
            item(key = "consent") {
                NovaCard(modifier = Modifier.widthIn(max = 720.dp)) {
                    NovaSectionHeader(
                        title = stringResource(R.string.consent_title),
                        icon = Icons.Rounded.CheckCircle,
                        iconTint = NovaGreen
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.consent_intro),
                        style = MaterialTheme.typography.bodyMedium,
                        color = NovaTextMain
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    NovaContentRepository.consentItems.forEach { item ->
                        NovaBulletLine(
                            prefixBold = item.label,
                            text = item.value,
                            dotColor = NovaGreen
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.consent_note),
                        style = MaterialTheme.typography.bodySmall,
                        fontStyle = FontStyle.Italic,
                        color = NovaTextMuted
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = NovaBgDark,
                        border = BorderStroke(
                            1.dp,
                            if (uiState.explicitConsentAccepted) NovaGreen else NovaBlue
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onConsentChanged(!uiState.explicitConsentAccepted) }
                            .testTag("explicit_consent_row")
                    ) {
                        Row(
                            verticalAlignment = Alignment.Top,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp)
                        ) {
                            Checkbox(
                                checked = uiState.explicitConsentAccepted,
                                onCheckedChange = onConsentChanged,
                                colors = CheckboxDefaults.colors(
                                    checkedColor = NovaGreen,
                                    uncheckedColor = NovaBlue,
                                    checkmarkColor = NovaBlueDark
                                ),
                                modifier = Modifier
                                    .size(48.dp)
                                    .testTag("explicit_consent_checkbox")
                            )
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(top = 6.dp, end = 8.dp)
                            ) {
                                Text(
                                    text = stringResource(R.string.consent_checkbox_label),
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = NovaTextMain
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = if (uiState.explicitConsentAccepted) {
                                        stringResource(R.string.consent_status_on)
                                    } else {
                                        stringResource(R.string.consent_status_off)
                                    },
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (uiState.explicitConsentAccepted) NovaGreen else NovaBlue
                                )
                            }
                        }
                    }
                }
            }

            // Security & E2EE Transparency Card
            item(key = "security") {
                NovaCard(modifier = Modifier.widthIn(max = 720.dp)) {
                    NovaSectionHeader(
                        title = stringResource(R.string.security_title),
                        icon = Icons.Rounded.Lock
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = stringResource(R.string.security_intro),
                        style = MaterialTheme.typography.bodyMedium,
                        color = NovaTextMain
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = NovaWarnSoftBg,
                        border = BorderStroke(1.dp, NovaWarn.copy(alpha = 0.5f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.Top,
                            modifier = Modifier.padding(14.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.WarningAmber,
                                contentDescription = null,
                                tint = NovaWarn,
                                modifier = Modifier
                                    .padding(top = 2.dp)
                                    .size(22.dp)
                            )
                            Column {
                                Text(
                                    text = stringResource(R.string.security_warning_title),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = NovaWarn
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = stringResource(R.string.security_warning_body),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = NovaWarn
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = stringResource(R.string.security_transparency_note),
                        style = MaterialTheme.typography.bodySmall,
                        color = NovaTextMuted
                    )
                }
            }

            // Account Deletion Card
            item(key = "deletion") {
                NovaCard(modifier = Modifier.widthIn(max = 720.dp)) {
                    NovaSectionHeader(
                        title = stringResource(R.string.delete_title),
                        icon = Icons.Rounded.DeleteOutline,
                        iconTint = NovaWarn
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = stringResource(R.string.delete_body),
                        style = MaterialTheme.typography.bodyMedium,
                        color = NovaTextMain
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedButton(
                        onClick = {
                            NovaIntents.openEmail(
                                context = context,
                                subject = NovaConstants.EMAIL_SUBJECT_DELETE
                            )
                        },
                        border = BorderStroke(1.dp, NovaWarn.copy(alpha = 0.6f)),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = NovaWarn),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .testTag("delete_account_email_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Email,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(R.string.delete_cta),
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
        }

        NovaScrollTopFab(
            visible = showScrollTop,
            onClick = { scope.launch { listState.animateScrollToItem(0) } },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 16.dp, bottom = 16.dp)
        )
    }
}

@Composable
private fun FaqAccordionItem(
    faq: FaqItem,
    expanded: Boolean,
    onToggle: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = NovaBgSoft,
        border = BorderStroke(1.dp, if (expanded) NovaBlue else NovaBorderSubtle),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onToggle)
            .testTag("faq_item_${faq.id}")
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = faq.question,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = NovaBlue,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = stringResource(R.string.cd_expand_faq),
                    tint = NovaBlue,
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .size(22.dp)
                )
            }
            AnimatedVisibility(visible = expanded) {
                Text(
                    text = faq.answer,
                    style = MaterialTheme.typography.bodyMedium,
                    color = NovaTextMain,
                    modifier = Modifier.padding(top = 10.dp)
                )
            }
        }
    }
}
