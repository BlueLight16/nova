# Nova ✨💙 (Android)

**Bağlantıda kalmanın daha mavi, daha hafif ve daha tatlı yolu!**

Bu proje, `BlueLight16/nova` web vitrininin **Kotlin + Jetpack Compose (Material 3)** ile yeniden yazılmış yerel Android uygulamasıdır.

## Öne Çıkan Özellikler

- **Keşfet (Ana Vitrin):** Nova tanıtımı, arkadaşa paylaşma / bağlantı kopyalama (`https://novapp1.netlify.app/`), Neden Nova? odak kartları, `v1.1` / `v1.0` sürüm notları ve etkileşimli platform durumu kartları (*Google Play*, *App Store*, *Windows*).
- **Özellikler & Hafiflik Profili:** Temel özellikler, Android sürümü (`Android 10`, `Android 12–14`, `Android 15+`) ve medya kalitesi (`Düşük`, `Standart`, `Yüksek`) seçicileriyle çalışan **Hafiflik & Akıcılık Profil Hesaplayıcı** (`<1 GB` hedef çubuğu) ve kategori filtreli **Yol Haritası**.
- **Gizlilik, KVKK & SSS:** Türkçe (`tr`) uyumlu canlı aramalı SSS akordeonu, KVKK Aydınlatma Metni, cihazda kalıcı olarak saklanan isteğe bağlı **Açık Rıza** tercihi, uçtan uca şifreleme bilgilendirmesi ve tek dokunuşla `"Hesabımı Sil"` e-posta taslağı.
- **İletişim:** Hazır mesaj şablon çipleri, karakter sayacı, canlı yeşil sohbet balonu önizlemesi, **WhatsApp'tan Gönder** / **E-posta ile Gönder** / **Mesajı Kopyala** / **Temizle** aksiyonları ve doğrudan e-posta & telefon bağlantıları.

## Teknik Yapı

- **Dil & UI:** Kotlin, Jetpack Compose, Material 3 (koyu tema: `#0B141A` / `#111B21` / `#53BDEB` / `#25D366`)
- **Tipografi:** Yerel olarak paketlenmiş `Plus Jakarta Sans` ve `Inter` fontları
- **Navigasyon:** Uyarlanabilir `NavigationBar` (telefon) / `NavigationRail` (geniş ekran) + Navigation Compose
- **Durum & Tercihler:** `AndroidViewModel` + `StateFlow` ve `SharedPreferences` (hesaplayıcı seçimleri, açık rıza tercihi ve mesaj taslağı)
- **İzinler:** Sıfır tehlikeli izin; dış uygulamalar `Intent.ACTION_VIEW`, `Intent.ACTION_SENDTO`, `Intent.ACTION_DIAL` ve `Intent.ACTION_SEND` ile açılır.

## Derleme

```bash
./gradlew :app:assembleDebug
```

Çıktı APK: `app/build/outputs/apk/debug/app-debug.apk`

## İletişim

- **E-posta:** `muratalp200812@gmail.com`
- **Telefon / WhatsApp:** `+90 530 971 48 14`
- **Web Vitrini:** [novapp1.netlify.app](https://novapp1.netlify.app/)
