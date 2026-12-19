package com.example.nova.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.nova.data.AndroidProfileOption
import com.example.nova.data.FaqItem
import com.example.nova.data.MediaQualityOption
import com.example.nova.data.NovaConstants
import com.example.nova.data.NovaContentRepository
import com.example.nova.data.NovaPreferences
import com.example.nova.data.RoadmapCategory
import com.example.nova.data.RoadmapGroup
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.Locale

data class NovaUiState(
    val selectedPlatformStatus: String? = null,
    val shareStatus: String? = null,
    val androidProfile: AndroidProfileOption = AndroidProfileOption.ANDROID_10,
    val mediaQuality: MediaQualityOption = MediaQualityOption.STANDARD,
    val roadmapFilter: RoadmapCategory = RoadmapCategory.ALL,
    val explicitConsentAccepted: Boolean = false,
    val faqSearchQuery: String = "",
    val expandedFaqIds: Set<String> = emptySet(),
    val contactMessage: String = "",
    val contactFeedback: ContactFeedback? = null
) {
    val performanceSummary: String
        get() = "⚡ ${androidProfile.smoothnessNote} • Tahmini önbellek/paket hedefi: ${mediaQuality.storageEstimate} 💙"

    val storageRatio: Float
        get() = (mediaQuality.maxEstimateMb / 1024f).coerceIn(0.05f, 1f)

    val filteredRoadmap: List<RoadmapGroup>
        get() = if (roadmapFilter == RoadmapCategory.ALL) {
            NovaContentRepository.roadmapGroups
        } else {
            NovaContentRepository.roadmapGroups.filter { it.category == roadmapFilter }
        }

    val filteredFaqs: List<FaqItem>
        get() {
            val trLocale = Locale.forLanguageTag("tr")
            val query = faqSearchQuery.trim().lowercase(trLocale)
            if (query.isEmpty()) return NovaContentRepository.faqItems
            return NovaContentRepository.faqItems.filter { faq ->
                faq.question.lowercase(trLocale).contains(query) ||
                    faq.answer.lowercase(trLocale).contains(query)
            }
        }

    val liveBubblePreview: String?
        get() = if (contactMessage.trim().isEmpty()) {
            null
        } else {
            "${NovaConstants.GREETING_PREFIX}\n$contactMessage"
        }
}

enum class FeedbackTone {
    SUCCESS,
    INFO,
    WARNING
}

data class ContactFeedback(
    val message: String,
    val tone: FeedbackTone
)

class NovaViewModel(application: Application) : AndroidViewModel(application) {
    private val preferences = NovaPreferences(application)

    private val _uiState = MutableStateFlow(
        NovaUiState(
            androidProfile = preferences.getAndroidProfile(),
            mediaQuality = preferences.getMediaQuality(),
            explicitConsentAccepted = preferences.isConsentAccepted(),
            contactMessage = preferences.getContactDraft()
        )
    )
    val uiState: StateFlow<NovaUiState> = _uiState.asStateFlow()

    fun onPlatformSelected(platformName: String) {
        _uiState.update {
            it.copy(
                selectedPlatformStatus = "🚀 $platformName için sürüm ÇOK YAKINDA! Yeni güncellemeler için takipte kal 💙✨"
            )
        }
    }

    fun onShareStatusUpdated(message: String) {
        _uiState.update { it.copy(shareStatus = message) }
    }

    fun onAndroidProfileChanged(option: AndroidProfileOption) {
        preferences.setAndroidProfile(option)
        _uiState.update { it.copy(androidProfile = option) }
    }

    fun onMediaQualityChanged(option: MediaQualityOption) {
        preferences.setMediaQuality(option)
        _uiState.update { it.copy(mediaQuality = option) }
    }

    fun onRoadmapFilterChanged(category: RoadmapCategory) {
        _uiState.update { it.copy(roadmapFilter = category) }
    }

    fun onConsentChanged(accepted: Boolean) {
        preferences.setConsentAccepted(accepted)
        _uiState.update { it.copy(explicitConsentAccepted = accepted) }
    }

    fun onFaqSearchChanged(query: String) {
        _uiState.update { it.copy(faqSearchQuery = query) }
    }

    fun onToggleFaq(id: String) {
        _uiState.update { state ->
            val updated = if (id in state.expandedFaqIds) {
                state.expandedFaqIds - id
            } else {
                state.expandedFaqIds + id
            }
            state.copy(expandedFaqIds = updated)
        }
    }

    fun onContactMessageChanged(text: String) {
        preferences.setContactDraft(text)
        _uiState.update { it.copy(contactMessage = text) }
    }

    fun onTemplateSelected(templateText: String, feedbackMessage: String) {
        preferences.setContactDraft(templateText)
        _uiState.update {
            it.copy(
                contactMessage = templateText,
                contactFeedback = ContactFeedback(feedbackMessage, FeedbackTone.INFO)
            )
        }
    }

    fun onClearMessage(feedbackMessage: String) {
        preferences.setContactDraft("")
        _uiState.update {
            it.copy(
                contactMessage = "",
                contactFeedback = ContactFeedback(feedbackMessage, FeedbackTone.INFO)
            )
        }
    }

    fun setContactFeedback(message: String, tone: FeedbackTone) {
        _uiState.update {
            it.copy(contactFeedback = ContactFeedback(message, tone))
        }
    }

    fun validatedContactMessage(emptyWarning: String): String? {
        val trimmed = _uiState.value.contactMessage.trim()
        if (trimmed.isEmpty()) {
            setContactFeedback(emptyWarning, FeedbackTone.WARNING)
            return null
        }
        return trimmed
    }
}
