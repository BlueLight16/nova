package com.example.nova.data

import android.content.Context

object NovaConstants {
    const val WHATSAPP_NUMBER = "905309714814"
    const val CONTACT_EMAIL = "muratalp200812@gmail.com"
    const val PHONE_DISPLAY = "+90 530 971 48 14"
    const val SITE_URL = "https://novapp1.netlify.app/"
    const val VERSION_TAG = "v1.1"
    const val EMAIL_SUBJECT_CONTACT = "Nova Android — İletişim Mesajı 💙"
    const val EMAIL_SUBJECT_DELETE = "Hesabımı Sil"
    const val GREETING_PREFIX = "Merhaba Nova 👋"
}

enum class AndroidProfileOption(
    val id: String,
    val label: String,
    val shortLabel: String,
    val smoothnessNote: String,
    val ramEfficiencyScore: Float
) {
    ANDROID_10(
        id = "android10",
        label = "Android 10 (Akıcı Mod Öncelikli)",
        shortLabel = "Android 10",
        smoothnessNote = "Android 10 üzerinde yağ gibi akıcılık ve düşük RAM yükü hedeflenir",
        ramEfficiencyScore = 0.88f
    ),
    ANDROID_12_14(
        id = "android12",
        label = "Android 12–14 (Dengeli Mod)",
        shortLabel = "Android 12–14",
        smoothnessNote = "Android 12–14 üzerinde dengeli bellek kullanımı ve hızlı geçişler sunulur",
        ramEfficiencyScore = 0.92f
    ),
    ANDROID_15_PLUS(
        id = "android15plus",
        label = "Android 15+ (Tam Deneyim)",
        shortLabel = "Android 15+",
        smoothnessNote = "Android 15+ üzerinde akıcı arayüz ve hızlı medya önizleme hedeflenir",
        ramEfficiencyScore = 0.96f
    );

    companion object {
        fun fromId(id: String?): AndroidProfileOption =
            entries.firstOrNull { it.id == id } ?: ANDROID_10
    }
}

enum class MediaQualityOption(
    val id: String,
    val label: String,
    val shortLabel: String,
    val storageEstimate: String,
    val maxEstimateMb: Int
) {
    LOW(
        id = "dusuk",
        label = "Düşük (En Az Veri/Depolama)",
        shortLabel = "Düşük",
        storageEstimate = "yaklaşık 160–320 MB (maksimum tasarruf, 1 GB altı)",
        maxEstimateMb = 320
    ),
    STANDARD(
        id = "standart",
        label = "Standart (Önerilen)",
        shortLabel = "Standart",
        storageEstimate = "yaklaşık 220–480 MB (1 GB altı hedefin içinde)",
        maxEstimateMb = 480
    ),
    HIGH(
        id = "yuksek",
        label = "Yüksek",
        shortLabel = "Yüksek",
        storageEstimate = "yaklaşık 350–680 MB (öncelik kalite, 1 GB altı hedef)",
        maxEstimateMb = 680
    );

    companion object {
        fun fromId(id: String?): MediaQualityOption =
            entries.firstOrNull { it.id == id } ?: STANDARD
    }
}

enum class RoadmapCategory(val label: String) {
    ALL("Tümü"),
    CHAT("Sohbet"),
    LIGHTWEIGHT("Hafiflik"),
    SECURITY("Güvenlik")
}

data class NewsItem(
    val id: String,
    val dateBadge: String,
    val title: String,
    val body: String
)

data class PlatformInfo(
    val id: String,
    val name: String,
    val displayTitle: String,
    val tag: String,
    val description: String
)

data class FeatureItem(
    val id: String,
    val title: String,
    val description: String
)

data class RoadmapGroup(
    val id: String,
    val category: RoadmapCategory,
    val title: String,
    val items: List<String>
)

data class KvkkDetailItem(
    val label: String,
    val value: String
)

data class FaqItem(
    val id: String,
    val question: String,
    val answer: String
)

data class ContactTemplate(
    val id: String,
    val label: String,
    val templateText: String
)

class NovaPreferences(context: Context) {
    private val prefs = context.getSharedPreferences("nova_prefs", Context.MODE_PRIVATE)

    fun isConsentAccepted(): Boolean = prefs.getBoolean(KEY_CONSENT, false)
    fun setConsentAccepted(accepted: Boolean) {
        prefs.edit().putBoolean(KEY_CONSENT, accepted).apply()
    }

    fun getAndroidProfile(): AndroidProfileOption =
        AndroidProfileOption.fromId(prefs.getString(KEY_ANDROID_PROFILE, null))

    fun setAndroidProfile(option: AndroidProfileOption) {
        prefs.edit().putString(KEY_ANDROID_PROFILE, option.id).apply()
    }

    fun getMediaQuality(): MediaQualityOption =
        MediaQualityOption.fromId(prefs.getString(KEY_MEDIA_QUALITY, null))

    fun setMediaQuality(option: MediaQualityOption) {
        prefs.edit().putString(KEY_MEDIA_QUALITY, option.id).apply()
    }

    fun getContactDraft(): String = prefs.getString(KEY_CONTACT_DRAFT, "") ?: ""
    fun setContactDraft(draft: String) {
        prefs.edit().putString(KEY_CONTACT_DRAFT, draft).apply()
    }

    private companion object {
        const val KEY_CONSENT = "explicit_consent_accepted"
        const val KEY_ANDROID_PROFILE = "android_profile"
        const val KEY_MEDIA_QUALITY = "media_quality"
        const val KEY_CONTACT_DRAFT = "contact_draft"
    }
}
