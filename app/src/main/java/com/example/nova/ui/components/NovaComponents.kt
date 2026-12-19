package com.example.nova.ui.components

import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.nova.R
import com.example.nova.data.NovaConstants
import com.example.nova.ui.theme.NovaBadgeBg
import com.example.nova.ui.theme.NovaBgCard
import com.example.nova.ui.theme.NovaBgSoft
import com.example.nova.ui.theme.NovaBlue
import com.example.nova.ui.theme.NovaBlueDark
import com.example.nova.ui.theme.NovaBorderCard
import com.example.nova.ui.theme.NovaBorderGreen
import com.example.nova.ui.theme.NovaBorderHero
import com.example.nova.ui.theme.NovaBorderSubtle
import com.example.nova.ui.theme.NovaGreen
import com.example.nova.ui.theme.NovaGreenSoftBg
import com.example.nova.ui.theme.NovaTextMain
import com.example.nova.ui.theme.NovaTextMuted

@Composable
fun NovaCard(
    modifier: Modifier = Modifier,
    borderColor: Color = NovaBorderSubtle,
    containerColor: Color = NovaBgCard,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = containerColor,
        border = BorderStroke(1.dp, borderColor),
        tonalElevation = 1.dp
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            content = content
        )
    }
}

@Composable
fun NovaMiniCard(
    modifier: Modifier = Modifier,
    borderColor: Color = NovaBorderCard,
    containerColor: Color = NovaBgSoft,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = containerColor,
        border = BorderStroke(1.dp, borderColor)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            content = content
        )
    }
}

@Composable
fun NovaSectionHeader(
    title: String,
    icon: ImageVector,
    iconTint: Color = NovaBlue,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = iconTint.copy(alpha = 0.14f)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier
                    .padding(7.dp)
                    .size(20.dp)
            )
        }
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            color = NovaBlue
        )
    }
}

@Composable
fun NovaPillBadge(
    text: String,
    modifier: Modifier = Modifier,
    backgroundColor: Color = NovaBadgeBg,
    borderColor: Color = NovaBorderHero,
    contentColor: Color = NovaBlue,
    icon: ImageVector? = null
) {
    Surface(
        modifier = modifier,
        shape = CircleShape,
        color = backgroundColor,
        border = BorderStroke(1.dp, borderColor)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = contentColor,
                    modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = contentColor
            )
        }
    }
}

@Composable
fun NovaSoonTag(
    text: String = stringResource(R.string.platform_soon_tag),
    modifier: Modifier = Modifier
) {
    NovaPillBadge(
        text = text,
        modifier = modifier,
        backgroundColor = NovaGreenSoftBg,
        borderColor = NovaBorderGreen,
        contentColor = NovaGreen
    )
}

@Composable
fun NovaBulletLine(
    text: String,
    modifier: Modifier = Modifier,
    dotColor: Color = NovaBlue,
    prefixBold: String? = null
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = "•",
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            color = dotColor
        )
        if (prefixBold != null) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = prefixBold,
                    style = MaterialTheme.typography.labelLarge,
                    color = NovaTextMain
                )
                Text(
                    text = text,
                    style = MaterialTheme.typography.bodyMedium,
                    color = NovaTextMuted
                )
            }
        } else {
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                color = NovaTextMain,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun NovaScrollTopFab(
    visible: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val description = stringResource(R.string.scroll_top)
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn() + scaleIn(initialScale = 0.85f),
        exit = fadeOut() + scaleOut(targetScale = 0.85f),
        modifier = modifier
    ) {
        FloatingActionButton(
            onClick = onClick,
            shape = CircleShape,
            containerColor = NovaBlue,
            contentColor = NovaBlueDark,
            elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 6.dp),
            modifier = Modifier
                .heightIn(min = 48.dp)
                .testTag("scroll_to_top_fab")
                .semantics { contentDescription = description }
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.KeyboardArrowUp,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

object NovaIntents {
    fun copyToClipboard(context: Context, label: String, text: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText(label, text))
    }

    fun openWhatsApp(context: Context, message: String): Boolean {
        val fullMessage = "${NovaConstants.GREETING_PREFIX}\n$message"
        val encoded = Uri.encode(fullMessage)
        val url = "https://wa.me/${NovaConstants.WHATSAPP_NUMBER}?text=$encoded"
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        return try {
            context.startActivity(intent)
            true
        } catch (_: ActivityNotFoundException) {
            false
        }
    }

    fun openEmail(
        context: Context,
        subject: String,
        body: String = ""
    ): Boolean {
        val uriBuilder = StringBuilder("mailto:${NovaConstants.CONTACT_EMAIL}")
            .append("?subject=").append(Uri.encode(subject))
        if (body.isNotEmpty()) {
            uriBuilder.append("&body=").append(Uri.encode(body))
        }
        val intent = Intent(Intent.ACTION_SENDTO, Uri.parse(uriBuilder.toString())).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        return try {
            context.startActivity(intent)
            true
        } catch (_: ActivityNotFoundException) {
            false
        }
    }

    fun openDialer(context: Context): Boolean {
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:+${NovaConstants.WHATSAPP_NUMBER}")).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        return try {
            context.startActivity(intent)
            true
        } catch (_: ActivityNotFoundException) {
            false
        }
    }

    fun shareSite(context: Context, chooserTitle: String) {
        copyToClipboard(context, "Nova URL", NovaConstants.SITE_URL)
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(
                Intent.EXTRA_TEXT,
                "Nova — Bağlantıda kalmanın en tatlı ve mavi yolu! 💙✨ ${NovaConstants.SITE_URL}"
            )
        }
        val chooser = Intent.createChooser(sendIntent, chooserTitle).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(chooser)
        } catch (_: ActivityNotFoundException) {
            // Clipboard already updated as primary fallback
        }
    }
}
