<!DOCTYPE html>
<html lang="tr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Nova — Bağlantıda Kalmanın En Tatlı ve Mavi Yolu ✨💙</title>
    <style>
        :root {
            --bg-dark: #0B141A;
            --bg-card: #111B21;
            --bg-soft: #18252E;
            --accent-blue: #53BDEB;
            --accent-green: #25D366;
            --accent-green-hover: #1ebe5d;
            --accent-warn: #FFB74D;
            --text-main: #E9EDEF;
            --text-muted: #9AAAB4;
            --border-subtle: rgba(83, 189, 235, 0.18);
        }

        * {
            box-sizing: border-box;
            scroll-behavior: smooth;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: var(--bg-dark);
            color: var(--text-main);
            line-height: 1.65;
            margin: 0;
            padding: 0;
        }

        .container {
            max-width: 1000px;
            margin: 0 auto;
            padding: 20px;
        }

        /* Üst Gezinme Çubuğu */
        .nav-bar {
            position: sticky;
            top: 10px;
            z-index: 40;
            background: rgba(17, 27, 33, 0.96);
            border: 1px solid var(--border-subtle);
            border-radius: 16px;
            padding: 12px 18px;
            display: flex;
            flex-wrap: wrap;
            justify-content: space-between;
            align-items: center;
            gap: 10px;
            margin-bottom: 24px;
        }

        .brand {
            font-weight: 800;
            font-size: 1.25em;
            color: var(--accent-blue);
            text-decoration: none;
        }

        .nav-links {
            display: flex;
            flex-wrap: wrap;
            gap: 8px;
            font-size: 0.9em;
        }

        .nav-links a {
            color: var(--text-main);
            text-decoration: none;
            padding: 6px 10px;
            border-radius: 10px;
        }

        .nav-links a:hover {
            background: rgba(83, 189, 235, 0.15);
            color: var(--accent-blue);
        }

        /* Hero / Ana Vitrin */
        .hero {
            background: linear-gradient(145deg, #111B21 0%, #142633 100%);
            border: 1px solid rgba(83, 189, 235, 0.28);
            border-radius: 22px;
            padding: 36px 24px;
            text-align: center;
            margin-bottom: 24px;
        }

        .badge {
            display: inline-block;
            background: rgba(83, 189, 235, 0.15);
            color: var(--accent-blue);
            border: 1px solid rgba(83, 189, 235, 0.35);
            padding: 6px 14px;
            border-radius: 999px;
            font-size: 0.85em;
            font-weight: 600;
            margin-bottom: 12px;
        }

        h1 {
            color: var(--accent-blue);
            font-size: 2.25em;
            margin: 8px 0 12px;
        }

        .hero-desc {
            max-width: 760px;
            margin: 0 auto 22px;
            font-size: 1.05em;
        }

        .micro-note {
            margin-top: 14px;
            font-size: 0.84em;
            color: var(--text-muted);
        }

        .cta-group {
            display: flex;
            flex-wrap: wrap;
            justify-content: center;
            gap: 12px;
        }

        .btn {
            display: inline-flex;
            align-items: center;
            justify-content: center;
            gap: 8px;
            padding: 11px 18px;
            border-radius: 12px;
            text-decoration: none;
            font-weight: 700;
            font-size: 0.94em;
            border: none;
            cursor: pointer;
        }

        .btn-primary {
            background: var(--accent-blue);
            color: #071016;
        }

        .btn-secondary {
            background: var(--bg-soft);
            color: var(--text-main);
            border: 1px solid var(--border-subtle);
        }

        .btn-green {
            background: var(--accent-green);
            color: #06140c;
        }

        .btn-green:hover {
            background: var(--accent-green-hover);
        }

        .card {
            background-color: var(--bg-card);
            border-radius: 18px;
            padding: 24px;
            margin-bottom: 22px;
            border: 1px solid var(--border-subtle);
        }

        .grid-2, .grid-3, .grid-4 {
            display: grid;
            gap: 16px;
            margin-top: 14px;
        }

        .grid-2 {
            grid-template-columns: repeat(auto-fit, minmax(270px, 1fr));
        }

        .grid-3 {
            grid-template-columns: repeat(auto-fit, minmax(240px, 1fr));
        }

        .grid-4 {
            grid-template-columns: repeat(auto-fit, minmax(205px, 1fr));
        }

        .mini-card {
            background-color: var(--bg-soft);
            border-radius: 14px;
            padding: 16px;
            border: 1px solid rgba(83, 189, 235, 0.14);
        }

        .mini-card h3 {
            margin: 0 0 8px;
            color: var(--accent-blue);
            font-size: 1.05em;
        }

        .news-date {
            display: inline-block;
            font-size: 0.8em;
            font-weight: 700;
            color: var(--accent-green);
            background: rgba(37, 211, 102, 0.14);
            border: 1px solid rgba(37, 211, 102, 0.35);
            padding: 2px 9px;
            border-radius: 999px;
            margin-bottom: 8px;
        }

        .transparency-strip {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(210px, 1fr));
            gap: 12px;
            background: var(--bg-soft);
            border: 1px solid rgba(83, 189, 235, 0.22);
            border-radius: 16px;
            padding: 14px 16px;
            margin-bottom: 22px;
            font-size: 0.9em;
        }

        .transparency-item strong {
            display: block;
            color: var(--accent-blue);
            font-size: 0.85em;
            margin-bottom: 2px;
        }

        .store-card {
            background: var(--bg-soft);
            border: 1px solid rgba(83, 189, 235, 0.22);
            border-radius: 16px;
            padding: 18px;
            text-align: left;
            color: var(--text-main);
            cursor: pointer;
            width: 100%;
        }

        .store-card:hover {
            border-color: var(--accent-blue);
        }

        .store-top {
            display: flex;
            justify-content: space-between;
            align-items: center;
            gap: 8px;
            margin-bottom: 8px;
        }

        .soon-tag {
            background: rgba(37, 211, 102, 0.16);
            color: var(--accent-green);
            border: 1px solid rgba(37, 211, 102, 0.4);
            padding: 3px 10px;
            border-radius: 999px;
            font-size: 0.78em;
            font-weight: 700;
        }

        h2 {
            color: var(--accent-blue);
            font-size: 1.32em;
            margin-top: 0;
            margin-bottom: 14px;
        }

        .highlight {
            color: var(--accent-green);
            font-weight: bold;
        }

        .warning {
            color: var(--accent-warn);
            background-color: rgba(255, 183, 77, 0.1);
            padding: 14px 16px;
            border-radius: 12px;
            border-left: 4px solid var(--accent-warn);
            margin-top: 14px;
        }

        ul {
            padding-left: 20px;
            margin-top: 6px;
        }

        li {
            margin-bottom: 9px;
        }

        .separator {
            border: 0;
            height: 2px;
            background: linear-gradient(to right, transparent, var(--accent-blue), transparent);
            margin: 32px 0;
        }

        /* SSS Akordeon & Arama */
        .search-input {
            width: 100%;
            background: var(--bg-dark);
            color: var(--text-main);
            border: 1px solid rgba(83, 189, 235, 0.35);
            border-radius: 12px;
            padding: 11px 14px;
            font-family: inherit;
            font-size: 0.95em;
            margin-bottom: 14px;
        }

        details.faq-item {
            background: var(--bg-soft);
            border: 1px solid rgba(83, 189, 235, 0.18);
            border-radius: 14px;
            padding: 14px 18px;
            margin-bottom: 12px;
        }

        details.faq-item summary {
            cursor: pointer;
            font-weight: 700;
            color: var(--accent-blue);
            list-style: none;
        }

        details.faq-item summary::-webkit-details-marker {
            display: none;
        }

        details.faq-item p {
            margin: 10px 0 0;
            color: var(--text-main);
            font-size: 0.96em;
        }

        .version-badge {
            display: inline-block;
            background: rgba(83, 189, 235, 0.16);
            color: var(--accent-blue);
            padding: 3px 10px;
            border-radius: 999px;
            font-size: 0.82em;
            font-weight: 700;
            margin-right: 8px;
        }

        /* Şablon Çipleri, Filtreler, Form & Canlı Baloncuğu */
        .chip-row {
            display: flex;
            flex-wrap: wrap;
            gap: 8px;
            margin-bottom: 12px;
        }

        .chip-btn {
            background: var(--bg-soft);
            color: var(--text-main);
            border: 1px solid rgba(83, 189, 235, 0.28);
            border-radius: 999px;
            padding: 6px 12px;
            font-size: 0.85em;
            cursor: pointer;
        }

        .chip-btn:hover, .chip-btn.active {
            border-color: var(--accent-green);
            color: var(--accent-green);
            background: rgba(37, 211, 102, 0.12);
        }

        .form-row {
            display: flex;
            flex-wrap: wrap;
            gap: 10px;
            align-items: center;
            margin-bottom: 12px;
        }

        .msg-box, .select-box {
            background: var(--bg-dark);
            color: var(--text-main);
            border: 1px solid rgba(83, 189, 235, 0.35);
            border-radius: 12px;
            padding: 12px 14px;
            font-family: inherit;
            font-size: 0.96em;
        }

        .msg-box {
            width: 100%;
            min-height: 110px;
            resize: vertical;
            margin-bottom: 10px;
        }

        .meta-bar {
            display: flex;
            flex-wrap: wrap;
            justify-content: space-between;
            gap: 8px;
            font-size: 0.85em;
            color: var(--text-muted);
            margin-bottom: 12px;
        }

        .chat-preview-wrap {
            background: linear-gradient(135deg, rgba(83, 189, 235, 0.12), rgba(37, 211, 102, 0.12));
            border: 1px solid rgba(37, 211, 102, 0.35);
            border-radius: 16px;
            padding: 14px 16px;
            margin-bottom: 14px;
        }

        .chat-preview-label {
            font-size: 0.82em;
            color: var(--accent-blue);
            font-weight: 700;
            margin-bottom: 8px;
        }

        .chat-bubble {
            background: #143629;
            border: 1px solid rgba(37, 211, 102, 0.45);
            color: #F0FFF6;
            border-radius: 14px 14px 4px 14px;
            padding: 12px 14px;
            white-space: pre-wrap;
            word-break: break-word;
            font-size: 0.95em;
        }

        .action-row {
            display: flex;
            flex-wrap: wrap;
            gap: 10px;
            align-items: center;
        }

        .feedback-msg {
            margin-top: 12px;
            font-size: 0.93em;
            font-weight: 600;
            color: var(--accent-green);
            min-height: 22px;
        }

        .checkbox-area {
            background-color: var(--bg-dark);
            padding: 14px;
            border-radius: 12px;
            border: 1px solid var(--accent-blue);
            margin-top: 16px;
            display: flex;
            align-items: center;
            gap: 12px;
        }

        .checkbox-area input[type="checkbox"] {
            width: 20px;
            height: 20px;
            accent-color: var(--accent-blue);
            flex-shrink: 0;
        }

        a.inline-link {
            color: var(--accent-blue);
            text-decoration: none;
            font-weight: 600;
        }

        /* Yukarı Çık Butonu */
        .top-btn {
            position: fixed;
            right: 20px;
            bottom: 20px;
            z-index: 45;
            background: var(--accent-blue);
            color: #071016;
            border: none;
            border-radius: 999px;
            padding: 11px 15px;
            font-weight: 800;
            font-size: 0.9em;
            cursor: pointer;
            box-shadow: 0 6px 20px rgba(0, 0, 0, 0.45);
            display: none;
        }

        /* Çok Sütunlu Footer */
        .footer {
            background: var(--bg-card);
            border: 1px solid var(--border-subtle);
            border-radius: 20px;
            margin-top: 36px;
            padding: 28px 24px 20px;
            color: var(--text-muted);
            font-size: 0.9em;
        }

        .footer-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(180px, 1fr));
            gap: 20px;
            margin-bottom: 22px;
        }

        .footer h4 {
            margin: 0 0 10px;
            color: var(--text-main);
            font-size: 0.98em;
        }

        .footer-list {
            list-style: none;
            padding: 0;
            margin: 0;
        }

        .footer-list li {
            margin-bottom: 7px;
        }

        .footer-list a {
            color: var(--text-muted);
            text-decoration: none;
        }

        .footer-list a:hover {
            color: var(--accent-blue);
        }

        .footer-bottom {
            display: flex;
            flex-wrap: wrap;
            justify-content: space-between;
            align-items: center;
            gap: 12px;
            padding-top: 16px;
            border-top: 1px solid rgba(83, 189, 235, 0.2);
            font-size: 0.86em;
        }
    </style>
</head>
<body>
    <div class="container">
        <!-- Üst Gezinme Çubuğu -->
        <nav class="nav-bar" aria-label="Ana gezinme menüsü">
            <a href="#ust" class="brand">✨ Nova</a>
            <div class="nav-links">
                <a href="#ozellikler">🚀 Özellikler</a>
                <a href="#yenilikler">📰 Yenilikler</a>
                <a href="#indir">📲 İndir</a>
                <a href="#yol-haritasi">💬 Yol Haritası</a>
                <a href="#sss">❓ SSS</a>
                <a href="#kvkk">📋 Gizlilik & KVKK</a>
                <a href="#iletisim">📬 Bize Ulaş</a>
            </div>
        </nav>

        <!-- Ana Vitrin -->
        <header id="ust" class="hero">
            <div class="badge">💙 Yeni Nesil İletişim • Android 10+ Akıcılık &lt;1 GB Hafiflik Hedefi</div>
            <h1>Nova — Bağlantıda Kalmanın En Tatlı ve Mavi Yolu ✨</h1>
            <p class="hero-desc">
                Nova; mesajlaşma, sesli/görüntülü iletişim ve kısa içerik deneyimini bir araya getiren,
                düşük RAM/depolama tüketimi ve hızlı tepki süresi hedefleyen yeni nesil iletişim platformudur.
                <span class="highlight">Tek farkı daha mavi, daha hafif ve daha tatlı olması!</span> 💙🚀
            </p>
            <div class="cta-group">
                <a href="#iletisim" class="btn btn-green">💚 Hemen Mesaj Gönder</a>
                <a href="#indir" class="btn btn-primary">📲 Platformları Gör</a>
                <button type="button" id="sayfaPaylasBtn" class="btn btn-secondary">🔗 Arkadaşına Paylaş</button>
            </div>
            <div id="paylasDurum" class="feedback-msg" aria-live="polite"></div>
            <div class="micro-note">* Veri ücretleri ve medya/önbellek tercihleri cihaz ve operatör koşullarına göre uygulanabilir.</div>
        </header>

        <!-- Son Güncelleme & Şeffaflık Bandı -->
        <section class="transparency-strip" aria-label="Son güncelleme ve şeffaflık özeti">
            <div class="transparency-item">
                <strong>📅 Son Güncelleme</strong>
                <span>5 Aralık 2026 • Sürüm <strong>v1.1</strong></span>
            </div>
            <div class="transparency-item">
                <strong>📱 Performans & Boyut Hedefi</strong>
                <span>Android 10+ akıcılık &amp; <strong>&lt;1 GB</strong> hafiflik hedefi</span>
            </div>
            <div class="transparency-item">
                <strong>🔐 Şifreleme & Altyapı</strong>
                <span>Google Firebase • Uçtan uca şifreleme şu an yok ⚠️</span>
            </div>
            <div class="transparency-item">
                <strong>🗑️ Veri Silme Süresi</strong>
                <span>Hesap silme talebinde en geç <strong>30 gün</strong> içinde</span>
            </div>
        </section>

        <!-- İki Sütunlu Odak Alanları -->
        <section class="card">
            <h2><span>💎</span> Neden Nova? Sade, Akıcı ve Samimi İletişim</h2>
            <div class="grid-2">
                <div class="mini-card">
                    <h3>🎙️📹 Sesli ve Görüntülü Aramalarla Bağda Kal</h3>
                    <p>WebRTC tabanlı görüşmeler, gruplarla sohbet ve sesli mesajlarla sevdiklerinle kopmadan iletişimde kal; ister mobilde ister büyük ekranda rahatça bağlan. 🌐✨</p>
                </div>
                <div class="mini-card">
                    <h3>⚡ Hızlı, Senkronize ve Hafif (&lt;1 GB Hedef)</h3>
                    <p>Android 10 ve üzeri cihazlarda akıcılık odaklı yapı, sade arayüz ve 1 GB altı hafiflik hedefiyle ağır uygulamaların hantallığı olmadan çalışmaya odaklanır. 📱💨</p>
                </div>
            </div>
        </section>

        <!-- Temel Özellikler & Hafiflik Profili -->
        <section id="ozellikler" class="card">
            <h2><span>🚀</span> Nova Özellikleri & Hafiflik Profili</h2>
            <div class="grid-4">
                <div class="mini-card">
                    <h3>💬 Hızlı Sohbet</h3>
                    <p>Düzenli mesaj akışı, tepkiler ve sade ekranlarla keyifli konuşmalar. ⚡📩</p>
                </div>
                <div class="mini-card">
                    <h3>👥 Gruplar & Durum</h3>
                    <p>Arkadaş/aile grupları, çıkartma/GIF/sesli not ve anlık paylaşım alanı. 🤝🎉</p>
                </div>
                <div class="mini-card">
                    <h3>🎨 Kişiselleştirme</h3>
                    <p>Mavi-tatlı temalar, medya kalitesi ve sade görünüm seçenekleri. ✨💙</p>
                </div>
                <div class="mini-card">
                    <h3>🔑 Kolay Giriş</h3>
                    <p>Anonim, Google, Facebook, X ve GitHub girişi; e-posta eşleşmesinde bağlantı. 🛡️🔗</p>
                </div>
            </div>

            <div class="mini-card" style="margin-top:16px;">
                <h3>🎛️ Hafiflik & Akıcılık Profil Hesaplayıcı (Önizleme)</h3>
                <p style="margin-bottom:10px;">Cihaz ve medya tercihini seçerek Nova'nın hafiflik yaklaşımını inceleyebilirsin:</p>
                <div class="action-row">
                    <select id="androidSecim" class="select-box" aria-label="Android sürümü seçin">
                        <option value="android10">Android 10 (Akıcı Mod Öncelikli)</option>
                        <option value="android12">Android 12–14 (Dengeli Mod)</option>
                        <option value="android15plus">Android 15+ (Tam Deneyim)</option>
                    </select>
                    <select id="medyaKaliteSecim" class="select-box" aria-label="Medya kalitesi seçin">
                        <option value="dusuk">Medya Kalitesi: Düşük (En Az Veri/Depolama)</option>
                        <option value="standart" selected>Medya Kalitesi: Standart (Önerilen)</option>
                        <option value="yuksek">Medya Kalitesi: Yüksek</option>
                    </select>
                </div>
                <div id="performansOzet" class="feedback-msg" aria-live="polite"></div>
            </div>
        </section>

        <!-- Son Haberler & Sürüm Notları -->
        <section id="yenilikler" class="card">
            <h2><span>📰</span> Son Haberler & Sürüm Notları</h2>
            <div class="grid-3">
                <div class="mini-card">
                    <div class="news-date">5 Aralık 2026 • v1.1</div>
                    <h3>💚 Bize Ulaş Yeşil Butonlar & Geri Bildirim Türü</h3>
                    <p>WhatsApp ve E-posta için yeşil gönder butonları, geri bildirim türü seçici, hazır şablon çipleri, canlı sohbet balonu önizlemesi, <code>Ctrl/Cmd + Enter</code> kısayolu ve "Çok Yakında!" mağaza kartları eklendi. 🚀✨</p>
                </div>
                <div class="mini-card">
                    <div class="news-date">5 Aralık 2026 • v1.1</div>
                    <h3>📱 Android 10+ & 1 GB Hafiflik Odaklı Yol Haritası</h3>
                    <p>Yol haritası kategori filtresi, son güncelleme & şeffaflık bandı, SSS canlı arama kutusu, sade görünüm ve önbellek temizleme detayları, mesaj düzenleme/sabitleme/sesli hız yol haritası ve "Yukarı Çık" butonu eklendi. ⚡💬</p>
                </div>
                <div class="mini-card">
                    <div class="news-date">Kasım 2026 • v1.0</div>
                    <h3>🛡️ KVKK, Açık Rıza ve Şeffaf Güvenlik Merkezi</h3>
                    <p>Nova resmi bilgilendirme vitrini, KVKK Aydınlatma Metni, Açık Rıza alanı, uçtan uca şifreleme bilgilendirmesi ve 30 günlük hesap silme süreci yayınlandı. 💙📋</p>
                </div>
            </div>
            <p style="margin-top:14px; margin-bottom:0;">
                <span class="version-badge">v1.1 Güncel Sürüm</span> Tüm son web ve yol haritası iyileştirmeleri <strong>v1.1</strong> çatısı altında birleştirilmiştir. 🌟
            </p>
        </section>

        <!-- İndir / Platform Kartları -->
        <section id="indir" class="card">
            <h2><span>📲</span> İndir ve Keşfet (Platform Durumu)</h2>
            <p>Kartlara tıklayarak platform durumunu kontrol edebilirsin — sürümler çok yakında geliyor! 🚀✨</p>
            <div class="grid-3">
                <button type="button" class="store-card" data-platform="Google Play (Android 10+)">
                    <div class="store-top">
                        <strong>🤖 Google Play</strong>
                        <span class="soon-tag">Çok Yakında! ✨</span>
                    </div>
                    <div>Android 10 ve üzeri cihazlarda akıcı çalışma ve 1 GB altı hafiflik hedefiyle hazırlanıyor. 📱💚</div>
                </button>

                <button type="button" class="store-card" data-platform="App Store (iOS)">
                    <div class="store-top">
                        <strong>🍎 App Store</strong>
                        <span class="soon-tag">Çok Yakında! 🍏</span>
                    </div>
                    <div>iPhone ve iPad deneyimi için hazırlıklarımız sürüyor; çok yakında burada! ✨💙</div>
                </button>

                <button type="button" class="store-card" data-platform="Windows Masaüstü">
                    <div class="store-top">
                        <strong>🪟 Windows</strong>
                        <span class="soon-tag">Çok Yakında! 💻</span>
                    </div>
                    <div>Masaüstünden pratik iletişim ve hızlı erişim için çok yakında aktif olacak! 🚀🌟</div>
                </button>
            </div>
            <div id="platformBildirim" class="feedback-msg" aria-live="polite"></div>
        </section>

        <!-- Uygulama Yol Haritası + Kategori Filtresi -->
        <section id="yol-haritasi" class="card">
            <h2><span>💬</span> Mesajlaşma Deneyimi Yol Haritası (Hiç Gıdık Eksik Kalmasın!)</h2>
            <p style="margin-bottom:10px;">Kategoriye göre süzerek inceleyebilirsin:</p>
            <div class="chip-row" role="group" aria-label="Yol haritası kategori filtresi">
                <button type="button" class="chip-btn active" data-road-filter="all">🌟 Tümü</button>
                <button type="button" class="chip-btn" data-road-filter="sohbet">💬 Sohbet</button>
                <button type="button" class="chip-btn" data-road-filter="hafiflik">⚡ Hafiflik &amp; 1 GB</button>
                <button type="button" class="chip-btn" data-road-filter="gizlilik">🛡️ Gizlilik</button>
            </div>

            <div class="grid-3">
                <div class="mini-card" data-road-cat="sohbet">
                    <h3>🗨️ Sohbet & İletişim Zenginliği</h3>
                    <ul>
                        <li>Sabitlenmiş duyuru / sohbet sabitleme ve mesaj arama 🔍📌</li>
                        <li>Mesaja yanıt verme, emoji tepkileri, mesaj düzenleme ve silme ✏️😊</li>
                        <li>Sesli mesaj dinleme hızı (<strong>1x / 1.5x / 2x</strong>) ve <strong>Taslak</strong> göstergesi 🎧📝</li>
                    </ul>
                </div>
                <div class="mini-card" data-road-cat="hafiflik">
                    <h3>📡 Android 10+ & 1 GB Altı İnce Ayarlar</h3>
                    <ul>
                        <li><strong>Sadece Wi-Fi'da indir</strong> ve büyük dosyaları sormadan indirme kuralı 📶💾</li>
                        <li><strong>30 günden eski önbellek temizleme</strong> ve <strong>Önbelleği Temizle</strong> aracı 🧹⚡</li>
                        <li><strong>Düşük Güç / Sade Görünüm Modu</strong> ile pil ve RAM tasarrufu 🔋💨</li>
                    </ul>
                </div>
                <div class="mini-card" data-road-cat="gizlilik">
                    <h3>🛡️ Güvenlik, Hesap & Şeffaflık</h3>
                    <ul>
                        <li><strong>Aktif Oturumlar / Cihaz Kontrolü</strong> ve çıkış yönetimi 🔑📱</li>
                        <li>Engellenenler listesi ve 8 saat / 1 hafta / süresiz sessize alma 🔕🚫</li>
                        <li>Özellik bazlı izin isteme ve <strong>KVKK & Şeffaflık Güncelleme Geçmişi</strong> 🛡️📋</li>
                    </ul>
                </div>
            </div>
        </section>

        <hr class="separator">

        <!-- KVKK Aydınlatma Metni -->
        <section id="kvkk" class="card">
            <h2><span>📋</span> KVKK Aydınlatma Metni</h2>
            <p><strong>Veri Sorumlusu:</strong> Nova (Murat Alp Yıldırım)</p>
            <p>6698 sayılı Kişisel Verilerin Korunması Kanunu ("KVKK") uyarınca, kişisel verileriniz aşağıda açıklanan kapsamda işlenmektedir:</p>
            <ul>
                <li><strong>İşlenen Veriler:</strong> Ad, e-posta, doğum tarihi, profil resmi, sohbet içerikleri, medya dosyaları ve kullanım verileri.</li>
                <li><strong>İşleme Amaçları:</strong> Hesap oluşturma, kimlik doğrulama, mesajlaşma hizmeti sunma, uygulama güvenliği ve performans iyileştirme.</li>
                <li><strong>Hukuki Sebepler:</strong> Sözleşmenin kurulması ve ifası, hukuki yükümlülüklerin yerine getirilmesi ve meşru menfaatlerimiz.</li>
                <li><strong>Aktarım:</strong> Verileriniz, altyapı hizmeti için <strong>Google Firebase (yurt dışı sunucular)</strong> üzerinde saklanmaktadır. Yasal zorunluluklar dışında üçüncü taraflarla paylaşılmaz.</li>
                <li><strong>Saklama Süresi:</strong> Hesabınız aktif olduğu sürece saklanır. Hesap silme talebinizde en geç <strong>30 gün içinde</strong> kalıcı olarak silinir.</li>
            </ul>
            <p>
                <strong>Haklarınız:</strong> KVKK'nın 11. maddesi kapsamındaki haklarınızı kullanmak için
                <a href="mailto:muratalp200812@gmail.com" class="inline-link">muratalp200812@gmail.com</a> adresine başvurabilirsiniz. ✉️
            </p>
            <div class="checkbox-area">
                <input type="checkbox" id="aydinlatmaOnay" disabled checked>
                <label for="aydinlatmaOnay">
                    <strong>Okudum ve anladım.</strong> (Bu bir onay değil, bilgilendirme geri bildirimidir.) 💙
                </label>
            </div>
        </section>

        <!-- Açık Rıza Metni -->
        <section id="acik-riza" class="card">
            <h2><span>✅</span> Açık Rıza Metni (Gerekli Durumlar İçin)</h2>
            <p>Aşağıdaki veri işleme faaliyetleri için <strong>açık rızanıza</strong> ihtiyaç duyulmaktadır:</p>
            <ul>
                <li><strong>Pazarlama İletişimi:</strong> Kampanya ve yeniliklerden haberdar olmak için e-posta/bildirim almak. 📣💌</li>
                <li><strong>Konum Verisi:</strong> Yakındaki kişileri bulmak için konumunuzun işlenmesi. 📍🧭</li>
            </ul>
            <p><em>Not: Bu faaliyetler için rıza vermek zorunlu değildir; rıza vermemeniz durumunda ilgili özellikler çalışmayacaktır.</em></p>
            <div class="checkbox-area">
                <input type="checkbox" id="acikRizaOnay">
                <div>
                    <label for="acikRizaOnay">
                        <strong>Yukarıdaki amaçlar için açık rıza veriyorum.</strong> (İsteğe bağlıdır, dilediğiniz zaman geri çekebilirsiniz.) ✨
                    </label>
                    <div id="rizaDurum" class="feedback-msg" aria-live="polite">Durum: İsteğe bağlı (henüz işaretlenmedi) 💙</div>
                </div>
            </div>
        </section>

        <!-- Güvenlik ve Giriş Yöntemleri -->
        <section id="guvenlik" class="card">
            <h2><span>🔐</span> Güvenlik, Giriş ve Şeffaflık Geçmişi</h2>
            <p>
                Nova'ya <strong>anonim giriş</strong>, <strong>Google</strong>, <strong>Facebook</strong>,
                <strong>X (Twitter)</strong> ve <strong>GitHub</strong> ile giriş yapabilirsiniz. E-posta eşleşmesi
                durumunda hesaplarınız otomatik olarak bağlanır. 🤝✨
            </p>
            <div class="warning">
                ⚠️ <strong>Önemli Güvenlik Uyarısı:</strong> Nova'da şu an için <strong>uçtan uca şifreleme bulunmamaktadır</strong>.
                Mesajlarınız Google Firebase'in güvenli sunucularında saklanır, ancak üçüncü taraflarca erişilebilme ihtimali vardır.
                Gelecek güncellemelerde bu özelliği eklemek için çalışıyoruz. 🔒🛠️
            </div>
            <p style="margin-top:14px; margin-bottom:0;">
                <strong>Şeffaflık Notu:</strong> Güvenlik ve KVKK metinlerindeki güncellemeler tarih ve sürüm notlarıyla kayıt altında tutulur. 📋✨
            </p>
        </section>

        <!-- Hesap Silme -->
        <section id="silme" class="card">
            <h2><span>🗑️</span> Hesap Silme</h2>
            <p>
                Hesabınızı silmek için uygulama içinden veya
                <a href="mailto:muratalp200812@gmail.com?subject=Hesab%C4%B1m%C4%B1%20Sil" class="inline-link">muratalp200812@gmail.com</a>
                adresine "Hesabımı Sil" konulu e-posta göndererek talepte bulunabilirsiniz. Talebiniz üzerine
                tüm verileriniz (mesajlar, medya, profil) en geç <strong>30 gün içinde</strong> kalıcı olarak silinir. 🧹💙
            </p>
        </section>

        <!-- SSS Akordeonu + Arama -->
        <section id="sss" class="card">
            <h2><span>❓</span> Sıkça Sorulan Sorular (SSS)</h2>
            <input
                type="search"
                id="sssArama"
                class="search-input"
                placeholder="🔍 Soru ara: örn. şifreleme, Android 10, 1 GB, silme, oturum..."
                aria-label="Sıkça sorulan sorularda ara"
            >

            <details class="faq-item">
                <summary>🔐 Uçtan uca şifreleme var mı?</summary>
                <p>Nova'da şu an için uçtan uca şifreleme bulunmamaktadır; veriler Google Firebase altyapısında saklanır. İlerleyen güncellemelerde güvenlik iyileştirmeleri hedeflenmektedir. ⚠️</p>
            </details>

            <details class="faq-item">
                <summary>📱 Android 10'da akıcı çalışır mı ve 1 GB hedefi nedir?</summary>
                <p>Nova; Android 10 ve üzeri cihazlarda akıcı çalışmayı ve gereksiz ağır bileşenlerden kaçınarak toplam boyut/önbellek tüketimini 1 GB sınırının altında tutmayı hedefler. ⚡💾</p>
            </details>

            <details class="faq-item">
                <summary>🧹 Önbellek temizleme ve medya indirme ayarları nasıl çalışacak?</summary>
                <p>Sadece Wi-Fi'da indirme, büyük dosya kontrolü, sade görünüm modu ve 30 günden eski önbellek dosyalarını temizleme seçenekleriyle depolama ve RAM dengesi korunur. 📶🧹</p>
            </details>

            <details class="faq-item">
                <summary>🗑️ Hesabımı ve verilerimi nasıl silebilirim?</summary>
                <p>Uygulama içinden veya <strong>muratalp200812@gmail.com</strong> adresine "Hesabımı Sil" konulu e-posta göndererek talepte bulunabilirsin; verilerin en geç 30 gün içinde kalıcı olarak silinir. 🧹</p>
            </details>

            <details class="faq-item">
                <summary>✅ Konum, bildirim ve açık rıza zorunlu mu?</summary>
                <p>Hayır! İsteğe bağlıdır; açık rıza vermezsen ilgili özellikler çalışmaz ama temel kullanım etkilenmez. İzinler açılışta değil, ilgili özellik kullanılınca istenir. 💙</p>
            </details>
            <div id="sssSonucNotu" class="feedback-msg" aria-live="polite"></div>
        </section>

        <!-- Bize Ulaş -->
        <section id="iletisim" class="card">
            <h2><span>📬</span> Bize Ulaş! Yeşil Butonla WhatsApp & E-posta 💚✉️</h2>
            <p>Geri bildirim türünü seç, hazır şablonlardan yararlan veya kendi mesajını yaz; yeşil butonla gönder ya da <code>Ctrl/Cmd + Enter</code> kısayolunu kullan! 👇💬</p>

            <div class="form-row">
                <label for="geriBildirimTur" style="font-weight:600;">🏷️ Tür:</label>
                <select id="geriBildirimTur" class="select-box" aria-label="Geri bildirim türü seçin">
                    <option value="[Öneri]">💡 Öneri</option>
                    <option value="[Hata]">🛠️ Hata</option>
                    <option value="[Performans / Android 10+]">📱 Performans / Android 10+</option>
                    <option value="[Gizlilik / KVKK]">🛡️ Gizlilik / KVKK</option>
                </select>
            </div>

            <div class="chip-row" aria-label="Hazır mesaj şablonları">
                <button type="button" class="chip-btn" data-template="Yeni bir önerim var: ">💡 Öneri göndermek istiyorum</button>
                <button type="button" class="chip-btn" data-template="Karşılaştığım bir hata/durum: ">🛠️ Hata bildirmek istiyorum</button>
                <button type="button" class="chip-btn" data-template="Android 10+ performans & 1 GB hafiflik notum: ">📱 Android 10+ geri bildirimi</button>
            </div>

            <label for="mesajMetni" style="display:block; margin-bottom:8px; font-weight:600;">
                ✍️ Mesajın:
            </label>
            <textarea
                id="mesajMetni"
                class="msg-box"
                placeholder="Mesajını buraya yazabilirsin cano... 💙✨"
            ></textarea>

            <div class="meta-bar">
                <span id="karakterSayaci">0 karakter</span>
                <span>Kısayol: Ctrl + Enter (veya Cmd + Enter) → WhatsApp 💚</span>
            </div>

            <div class="chat-preview-wrap">
                <div class="chat-preview-label">💬 Canlı Mesaj Önizleme Baloncuğu</div>
                <div id="canliBalon" class="chat-bubble">Merhaba Nova 👋 [Öneri]
Mesajını yazdığında burada tatlı bir sohbet balonu olarak görünecek! 💙✨</div>
            </div>

            <div class="action-row">
                <button type="button" id="whatsappGonderBtn" class="btn btn-green">
                    💚 WhatsApp'tan Gönder
                </button>
                <button type="button" id="mailGonderBtn" class="btn btn-green">
                    ✉️ E-posta ile Gönder
                </button>
                <button type="button" id="mesajKopyalaBtn" class="btn btn-secondary">
                    📋 Mesajı Kopyala
                </button>
                <button type="button" id="mesajTemizleBtn" class="btn btn-secondary">
                    🧹 Temizle
                </button>
            </div>

            <div id="mesajDurum" class="feedback-msg" aria-live="polite"></div>

            <hr class="separator" style="margin: 22px 0;">
            <p><strong>Doğrudan E-posta:</strong> <a href="mailto:muratalp200812@gmail.com" class="inline-link">muratalp200812@gmail.com</a></p>
            <p><strong>Doğrudan Telefon / WhatsApp:</strong> +90 530 971 48 14</p>
            <p>Nova'yı tercih ettiğin ve bizimle olduğun için teşekkürler! 💙🌟</p>
        </section>

        <!-- Çok Sütunlu Footer -->
        <footer class="footer">
            <div class="footer-grid">
                <div>
                    <h4>✨ Nova</h4>
                    <ul class="footer-list">
                        <li><a href="#ozellikler">🚀 Özellikler</a></li>
                        <li><a href="#yenilikler">📰 Son Haberler & v1.1</a></li>
                        <li><a href="#yol-haritasi">💬 Yol Haritası</a></li>
                        <li><a href="#sss">❓ SSS</a></li>
                    </ul>
                </div>
                <div>
                    <h4>🛡️ Gizlilik & Hukuk</h4>
                    <ul class="footer-list">
                        <li><a href="#kvkk">📋 KVKK Aydınlatma</a></li>
                        <li><a href="#acik-riza">✅ Açık Rıza</a></li>
                        <li><a href="#guvenlik">🔐 Güvenlik & Şifreleme</a></li>
                        <li><a href="#silme">🗑️ Hesap Silme</a></li>
                    </ul>
                </div>
                <div>
                    <h4>📲 Kullan & İndir</h4>
                    <ul class="footer-list">
                        <li><a href="#indir">🤖 Google Play (Çok Yakında)</a></li>
                        <li><a href="#indir">🍎 App Store (Çok Yakında)</a></li>
                        <li><a href="#indir">🪟 Windows (Çok Yakında)</a></li>
                        <li><a href="#ust">🌐 Web Vitrini</a></li>
                    </ul>
                </div>
                <div>
                    <h4>📬 İletişim</h4>
                    <ul class="footer-list">
                        <li><a href="#iletisim">💚 Bize Ulaş</a></li>
                        <li><a href="mailto:muratalp200812@gmail.com">✉️ muratalp200812@gmail.com</a></li>
                        <li><a href="tel:+905309714814">📞 +90 530 971 48 14</a></li>
                    </ul>
                </div>
            </div>
            <div class="footer-bottom">
                <div>© 2026 Nova — Tüm Hakları Saklıdır. 💙 • Google Play, Google Cloud ve 6698 sayılı KVKK gereksinimlerine uygun bilgilendirme sayfası.</div>
                <div>🌍 Dil / Bölge: <strong>Türkçe (TR)</strong></div>
            </div>
        </footer>
    </div>

    <button type="button" id="yukariCikBtn" class="top-btn" aria-label="Sayfa başına dön">⬆️ Yukarı Çık</button>

    <script>
        const WHATSAPP_NUMARA = '905309714814';
        const ILETISIM_EPOSTA = 'muratalp200812@gmail.com';
        const SITE_URL = 'https://novapp1.netlify.app/';

        const turSecim = document.getElementById('geriBildirimTur');
        const mesajInput = document.getElementById('mesajMetni');
        const whatsappBtn = document.getElementById('whatsappGonderBtn');
        const mailBtn = document.getElementById('mailGonderBtn');
        const kopyalaBtn = document.getElementById('mesajKopyalaBtn');
        const temizleBtn = document.getElementById('mesajTemizleBtn');
        const mesajDurum = document.getElementById('mesajDurum');
        const karakterSayaci = document.getElementById('karakterSayaci');
        const canliBalon = document.getElementById('canliBalon');

        function seciliTurEtiketi() {
            return turSecim && turSecim.value ? turSecim.value : '[Genel]';
        }

        function bicimliMesajOlustur(icerik) {
            return `Merhaba Nova 👋 ${seciliTurEtiketi()}\n${icerik}`;
        }

        function balonVeSayaciGuncelle() {
            const hamMetin = mesajInput ? mesajInput.value : '';
            const kirpilmis = hamMetin.trim();
            const etiket = seciliTurEtiketi();

            if (karakterSayaci) {
                karakterSayaci.textContent = `${hamMetin.length} karakter`;
            }
            if (canliBalon) {
                if (kirpilmis) {
                    canliBalon.textContent = `Merhaba Nova 👋 ${etiket}\n${hamMetin}`;
                } else {
                    canliBalon.textContent = `Merhaba Nova 👋 ${etiket}\nMesajını yazdığında burada tatlı bir sohbet balonu olarak görünecek! 💙✨`;
                }
            }
        }

        function mesajAlVeDogrula() {
            const icerik = (mesajInput ? mesajInput.value : '').trim();
            if (!icerik) {
                if (mesajDurum) {
                    mesajDurum.style.color = '#FFB74D';
                    mesajDurum.textContent = '⚠️ Önce kutuya göndermek istediğin mesajı yazmalısın cano!';
                }
                if (mesajInput) mesajInput.focus();
                return null;
            }
            return icerik;
        }

        function whatsappGonder() {
            const icerik = mesajAlVeDogrula();
            if (!icerik) return;
            const tamMesaj = bicimliMesajOlustur(icerik);
            const waUrl = `https://wa.me/${WHATSAPP_NUMARA}?text=${encodeURIComponent(tamMesaj)}`;
            window.open(waUrl, '_blank', 'noopener,noreferrer');
            if (mesajDurum) {
                mesajDurum.style.color = '#25D366';
                mesajDurum.textContent = '✅ WhatsApp mesaj penceresi hazırlandı! 💚';
            }
        }

        function mailGonder() {
            const icerik = mesajAlVeDogrula();
            if (!icerik) return;
            const konu = encodeURIComponent(`Nova Web ${seciliTurEtiketi()} — İletişim Mesajı 💙`);
            const govde = encodeURIComponent(bicimliMesajOlustur(icerik));
            window.location.href = `mailto:${ILETISIM_EPOSTA}?subject=${konu}&body=${govde}`;
            if (mesajDurum) {
                mesajDurum.style.color = '#25D366';
                mesajDurum.textContent = '✅ E-posta taslağı oluşturuldu! ✉️💚';
            }
        }

        if (turSecim) {
            turSecim.addEventListener('change', balonVeSayaciGuncelle);
        }

        if (mesajInput) {
            mesajInput.addEventListener('input', balonVeSayaciGuncelle);
            mesajInput.addEventListener('keydown', (e) => {
                if ((e.ctrlKey || e.metaKey) && e.key === 'Enter') {
                    e.preventDefault();
                    whatsappGonder();
                }
            });
        }

        document.querySelectorAll('.chip-btn[data-template]').forEach((chip) => {
            chip.addEventListener('click', () => {
                if (!mesajInput) return;
                mesajInput.value = chip.getAttribute('data-template') || '';
                balonVeSayaciGuncelle();
                mesajInput.focus();
                if (mesajDurum) {
                    mesajDurum.style.color = '#53BDEB';
                    mesajDurum.textContent = '✨ Şablon eklendi; devamını yazıp yeşil butonla gönderebilirsin!';
                }
            });
        });

        if (whatsappBtn) whatsappBtn.addEventListener('click', whatsappGonder);
        if (mailBtn) mailBtn.addEventListener('click', mailGonder);

        if (kopyalaBtn) {
            kopyalaBtn.addEventListener('click', async () => {
                const icerik = mesajAlVeDogrula();
                if (!icerik) return;
                try {
                    await navigator.clipboard.writeText(bicimliMesajOlustur(icerik));
                    if (mesajDurum) {
                        mesajDurum.style.color = '#25D366';
                        mesajDurum.textContent = '📋 Mesaj panoya kopyalandı! ✨';
                    }
                } catch (_) {
                    if (mesajDurum) {
                        mesajDurum.style.color = '#FFB74D';
                        mesajDurum.textContent = '⚠️ Panoya kopyalama izni engellendi; metni manuel kopyalayabilirsin.';
                    }
                }
            });
        }

        if (temizleBtn) {
            temizleBtn.addEventListener('click', () => {
                if (mesajInput) {
                    mesajInput.value = '';
                    balonVeSayaciGuncelle();
                    mesajInput.focus();
                }
                if (mesajDurum) {
                    mesajDurum.style.color = '#53BDEB';
                    mesajDurum.textContent = '🧹 Kutu temizlendi.';
                }
            });
        }

        const roadButtons = document.querySelectorAll('.chip-btn[data-road-filter]');
        const roadCards = document.querySelectorAll('#yol-haritasi .mini-card[data-road-cat]');
        roadButtons.forEach((btn) => {
            btn.addEventListener('click', () => {
                const filter = btn.getAttribute('data-road-filter') || 'all';
                roadButtons.forEach((b) => b.classList.remove('active'));
                btn.classList.add('active');
                roadCards.forEach((card) => {
                    const cat = card.getAttribute('data-road-cat');
                    card.style.display = filter === 'all' || cat === filter ? '' : 'none';
                });
            });
        });

        const sayfaPaylasBtn = document.getElementById('sayfaPaylasBtn');
        const paylasDurum = document.getElementById('paylasDurum');
        if (sayfaPaylasBtn) {
            sayfaPaylasBtn.addEventListener('click', async () => {
                try {
                    await navigator.clipboard.writeText(SITE_URL);
                    if (paylasDurum) {
                        paylasDurum.style.color = '#25D366';
                        paylasDurum.textContent = `🔗 Bağlantı kopyalandı: ${SITE_URL} — Arkadaşına gönül rahatlığıyla atabilirsin! 💙`;
                    }
                } catch (_) {
                    if (paylasDurum) {
                        paylasDurum.style.color = '#53BDEB';
                        paylasDurum.textContent = `🔗 Bağlantımız: ${SITE_URL}`;
                    }
                }
            });
        }

        const platformBildirim = document.getElementById('platformBildirim');
        document.querySelectorAll('.store-card').forEach((kart) => {
            kart.addEventListener('click', () => {
                const platformAdi = kart.getAttribute('data-platform') || 'Bu platform';
                if (platformBildirim) {
                    platformBildirim.style.color = '#25D366';
                    platformBildirim.textContent = `🚀 ${platformAdi} için sürüm ÇOK YAKINDA! Yeni güncellemeler için takipte kal 💙✨`;
                }
            });
        });

        const androidSecim = document.getElementById('androidSecim');
        const medyaKaliteSecim = document.getElementById('medyaKaliteSecim');
        const performansOzet = document.getElementById('performansOzet');

        function performansiGuncelle() {
            if (!androidSecim || !medyaKaliteSecim || !performansOzet) return;
            const os = androidSecim.value;
            const kalite = medyaKaliteSecim.value;

            let depolamaTahmini = 'yaklaşık 220–480 MB (1 GB altı hedefin içinde)';
            if (kalite === 'dusuk') depolamaTahmini = 'yaklaşık 160–320 MB (maksimum tasarruf, 1 GB altı)';
            if (kalite === 'yuksek') depolamaTahmini = 'yaklaşık 350–680 MB (öncelik kalite, 1 GB altı hedef)';

            let akicilikNotu = 'Android 10 üzerinde yağ gibi akıcılık ve düşük RAM yükü hedeflenir';
            if (os === 'android12') akicilikNotu = 'Android 12–14 üzerinde dengeli bellek kullanımı ve hızlı geçişler sunulur';
            if (os === 'android15plus') akicilikNotu = 'Android 15+ üzerinde akıcı arayüz ve hızlı medya önizleme hedeflenir';

            performansOzet.style.color = '#25D366';
            performansOzet.textContent = `⚡ ${akicilikNotu} • Tahmini önbellek/paket hedefi: ${depolamaTahmini} 💙`;
        }

        if (androidSecim && medyaKaliteSecim) {
            androidSecim.addEventListener('change', performansiGuncelle);
            medyaKaliteSecim.addEventListener('change', performansiGuncelle);
            performansiGuncelle();
        }

        const sssArama = document.getElementById('sssArama');
        const sssSonucNotu = document.getElementById('sssSonucNotu');
        const sssOgeleri = document.querySelectorAll('#sss details.faq-item');

        if (sssArama) {
            sssArama.addEventListener('input', () => {
                const aranan = sssArama.value.trim().toLocaleLowerCase('tr');
                let eslesen = 0;

                sssOgeleri.forEach((og) => {
                    const icerik = og.textContent.toLocaleLowerCase('tr');
                    const gorunsun = !aranan || icerik.includes(aranan);
                    og.style.display = gorunsun ? '' : 'none';
                    if (gorunsun) eslesen += 1;
                });

                if (sssSonucNotu) {
                    if (!aranan) {
                        sssSonucNotu.textContent = '';
                    } else if (eslesen === 0) {
                        sssSonucNotu.style.color = '#FFB74D';
                        sssSonucNotu.textContent = '🔎 Bu kelimeyle eşleşen soru bulunamadı; aşağıdan doğrudan bize yazabilirsin! 💙';
                    } else {
                        sssSonucNotu.style.color = '#25D366';
                        sssSonucNotu.textContent = `✅ ${eslesen} soru gösteriliyor.`;
                    }
                }
            });
        }

        const rizaCheckbox = document.getElementById('acikRizaOnay');
        const rizaDurum = document.getElementById('rizaDurum');
        if (rizaCheckbox && rizaDurum) {
            rizaCheckbox.addEventListener('change', () => {
                if (rizaCheckbox.checked) {
                    rizaDurum.textContent = 'Durum: Açık rıza seçildi (isteğe bağlı tercih) ✅';
                    rizaDurum.style.color = '#25D366';
                } else {
                    rizaDurum.textContent = 'Durum: İsteğe bağlı (henüz işaretlenmedi) 💙';
                    rizaDurum.style.color = '#53BDEB';
                }
            });
        }

        const yukariCikBtn = document.getElementById('yukariCikBtn');
        window.addEventListener('scroll', () => {
            if (!yukariCikBtn) return;
            yukariCikBtn.style.display = window.scrollY > 360 ? 'inline-flex' : 'none';
        });
        if (yukariCikBtn) {
            yukariCikBtn.addEventListener('click', () => {
                window.scrollTo({ top: 0, behavior: 'smooth' });
            });
        }
    </script>
</body>
</html>
