package com.example.nova.data

object NovaContentRepository {

    val features: List<FeatureItem> = listOf(
        FeatureItem(
            id = "chat",
            title = "Hızlı Sohbet",
            description = "Düzenli mesaj akışı, tepkiler ve sade ekranlarla keyifli konuşmalar."
        ),
        FeatureItem(
            id = "groups",
            title = "Gruplar & Durum",
            description = "Arkadaş/aile grupları, çıkartma/GIF/sesli not ve anlık paylaşım alanı."
        ),
        FeatureItem(
            id = "themes",
            title = "Kişiselleştirme",
            description = "Mavi-tatlı temalar, medya kalitesi ve sade görünüm seçenekleri."
        ),
        FeatureItem(
            id = "signin",
            title = "Kolay Giriş",
            description = "Anonim, Google, Facebook, X ve GitHub girişi; e-posta eşleşmesinde bağlantı."
        )
    )

    val newsItems: List<NewsItem> = listOf(
        NewsItem(
            id = "news_v11_contact",
            dateBadge = "5 Aralık 2026 • v1.1",
            title = "Bize Ulaş Yeşil Butonlar & Canlı Balon",
            body = "WhatsApp ve E-posta için yeşil gönder butonları, hazır şablon çipleri, canlı sohbet balonu önizlemesi ve \"Çok Yakında!\" mağaza kartları eklendi."
        ),
        NewsItem(
            id = "news_v11_roadmap",
            dateBadge = "5 Aralık 2026 • v1.1",
            title = "Android 10+ & 1 GB Hafiflik Odaklı Yol Haritası",
            body = "SSS canlı arama kutusu, sade görünüm ve önbellek temizleme detayları, mesaj düzenleme/sabitleme/sesli hız yol haritası ve \"Yukarı Çık\" butonu eklendi."
        ),
        NewsItem(
            id = "news_v10_kvkk",
            dateBadge = "Kasım 2026 • v1.0",
            title = "KVKK, Açık Rıza ve Şeffaf Güvenlik Merkezi",
            body = "Nova resmi bilgilendirme vitrini, KVKK Aydınlatma Metni, Açık Rıza alanı, uçtan uca şifreleme durumu ve 30 günlük hesap silme süreci yayınlandı."
        )
    )

    val platforms: List<PlatformInfo> = listOf(
        PlatformInfo(
            id = "android",
            name = "Google Play (Android 10+)",
            displayTitle = "Google Play",
            tag = "Çok Yakında!",
            description = "Android 10 ve üzeri cihazlarda akıcı çalışma ve 1 GB altı hafiflik hedefiyle hazırlanıyor."
        ),
        PlatformInfo(
            id = "ios",
            name = "App Store (iOS)",
            displayTitle = "App Store",
            tag = "Çok Yakında!",
            description = "iPhone ve iPad deneyimi için hazırlıklarımız sürüyor; çok yakında burada!"
        ),
        PlatformInfo(
            id = "windows",
            name = "Windows Masaüstü",
            displayTitle = "Windows",
            tag = "Çok Yakında!",
            description = "Masaüstünden pratik iletişim ve hızlı erişim için çok yakında aktif olacak!"
        )
    )

    val roadmapGroups: List<RoadmapGroup> = listOf(
        RoadmapGroup(
            id = "chat_richness",
            category = RoadmapCategory.CHAT,
            title = "Sohbet & İletişim Zenginliği",
            items = listOf(
                "Sabitlenmiş duyuru / sohbet sabitleme ve mesaj arama",
                "Mesaja yanıt verme, emoji tepkileri, mesaj düzenleme ve silme",
                "Sesli mesaj dinleme hızı (1x / 1.5x / 2x) ve Taslak göstergesi"
            )
        ),
        RoadmapGroup(
            id = "lightweight_tweaks",
            category = RoadmapCategory.LIGHTWEIGHT,
            title = "Android 10+ & 1 GB Altı İnce Ayarlar",
            items = listOf(
                "Sadece Wi-Fi'da indir ve büyük dosyaları sormadan indirme kuralı",
                "30 günden eski önbellek temizleme ve Önbelleği Temizle aracı",
                "Düşük Güç / Sade Görünüm Modu ile pil ve RAM tasarrufu"
            )
        ),
        RoadmapGroup(
            id = "security_account",
            category = RoadmapCategory.SECURITY,
            title = "Güvenlik, Hesap & Şeffaflık",
            items = listOf(
                "Aktif Oturumlar / Cihaz Kontrolü ve çıkış yönetimi",
                "Engellenenler listesi ve 8 saat / 1 hafta / süresiz sessize alma",
                "Özellik bazlı izin isteme ve KVKK & Şeffaflık Güncelleme Geçmişi"
            )
        )
    )

    val kvkkDetails: List<KvkkDetailItem> = listOf(
        KvkkDetailItem(
            label = "İşlenen Veriler",
            value = "Ad, e-posta, doğum tarihi, profil resmi, sohbet içerikleri, medya dosyaları ve kullanım verileri."
        ),
        KvkkDetailItem(
            label = "İşleme Amaçları",
            value = "Hesap oluşturma, kimlik doğrulama, mesajlaşma hizmeti sunma, uygulama güvenliği ve performans iyileştirme."
        ),
        KvkkDetailItem(
            label = "Hukuki Sebepler",
            value = "Sözleşmenin kurulması ve ifası, hukuki yükümlülüklerin yerine getirilmesi ve meşru menfaatlerimiz."
        ),
        KvkkDetailItem(
            label = "Aktarım",
            value = "Verileriniz, altyapı hizmeti için Google Firebase (yurt dışı sunucular) üzerinde saklanmaktadır. Yasal zorunluluklar dışında üçüncü taraflarla paylaşılmaz."
        ),
        KvkkDetailItem(
            label = "Saklama Süresi",
            value = "Hesabınız aktif olduğu sürece saklanır. Hesap silme talebinizde en geç 30 gün içinde kalıcı olarak silinir."
        )
    )

    val consentItems: List<KvkkDetailItem> = listOf(
        KvkkDetailItem(
            label = "Pazarlama İletişimi",
            value = "Kampanya ve yeniliklerden haberdar olmak için e-posta/bildirim almak."
        ),
        KvkkDetailItem(
            label = "Konum Verisi",
            value = "Yakındaki kişileri bulmak için konumunuzun işlenmesi."
        )
    )

    val faqItems: List<FaqItem> = listOf(
        FaqItem(
            id = "faq_e2ee",
            question = "Uçtan uca şifreleme var mı?",
            answer = "Nova'da şu an için uçtan uca şifreleme bulunmamaktadır; veriler Google Firebase altyapısında saklanır. İlerleyen güncellemelerde güvenlik iyileştirmeleri hedeflenmektedir."
        ),
        FaqItem(
            id = "faq_android10",
            question = "Android 10'da akıcı çalışır mı ve 1 GB hedefi nedir?",
            answer = "Nova; Android 10 ve üzeri cihazlarda akıcı çalışmayı ve gereksiz ağır bileşenlerden kaçınarak toplam boyut/önbellek tüketimini 1 GB sınırının altında tutmayı hedefler."
        ),
        FaqItem(
            id = "faq_cache",
            question = "Önbellek temizleme ve medya indirme ayarları nasıl çalışacak?",
            answer = "Sadece Wi-Fi'da indirme, büyük dosya kontrolü, sade görünüm modu ve 30 günden eski önbellek dosyalarını temizleme seçenekleriyle depolama ve RAM dengesi korunur."
        ),
        FaqItem(
            id = "faq_delete",
            question = "Hesabımı ve verilerimi nasıl silebilirim?",
            answer = "Uygulama içinden veya muratalp200812@gmail.com adresine \"Hesabımı Sil\" konulu e-posta göndererek talepte bulunabilirsin; verilerin en geç 30 gün içinde kalıcı olarak silinir."
        ),
        FaqItem(
            id = "faq_consent",
            question = "Konum, bildirim ve açık rıza zorunlu mu?",
            answer = "Hayır! İsteğe bağlıdır; açık rıza vermezsen ilgili özellikler çalışmaz ama temel kullanım etkilenmez. İzinler açılışta değil, ilgili özellik kullanılınca istenir."
        )
    )

    val contactTemplates: List<ContactTemplate> = listOf(
        ContactTemplate(
            id = "tpl_idea",
            label = "Öneri gönder",
            templateText = "Selam Nova! Yeni bir önerim var: "
        ),
        ContactTemplate(
            id = "tpl_bug",
            label = "Hata bildir",
            templateText = "Selam Nova! Karşılaştığım bir hata/durum: "
        ),
        ContactTemplate(
            id = "tpl_perf",
            label = "Android 10+ notu",
            templateText = "Selam Nova! Android 10+ performans & 1 GB hafiflik notum: "
        )
    )
}
