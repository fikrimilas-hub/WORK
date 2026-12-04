# MRYTECH Web Sitesi Projesi

## Amaç

Mevcut MRYTECH web tasarımını ve ilgili şirket materyallerini inceleyerek içerik, kullanıcı deneyimi, görsel tutarlılık, mobil kullanım ve dönüşüm açısından iyileştirme önerileri hazırlamak; onaylanan geliştirmeleri mevcut Wix sitesi üzerinde uygulamak.

## İnceleme girdileri

- Mevcut Wix sitesinin herkese açık URL'si veya önizleme bağlantısı
- Varsa Wix düzenleyici erişimi ya da siteyi tanımlayan bilgiler
- Şirket tanıtımı, hizmetler/ürünler ve hedef kitle dokümanları
- Logo, marka renkleri, fontlar ve fotoğraf/görsel arşivi
- Varsa mevcut metinler, sunumlar, kataloglar ve müşteri referansları
- Öncelikli hedefler: ör. teklif talebi, telefon/WhatsApp iletişimi, satış veya marka güveni

## Çalışma akışı

1. Paylaşılan materyalleri envanterleyip MRYTECH'in hedef kitlesini ve ana teklifini çıkar.
2. Mevcut sayfaları masaüstü ve mobil kullanım, içerik hiyerarşisi, erişilebilirlik, SEO ve iletişim akışı bakımından değerlendir.
3. Önceliklendirilmiş önerileri ve önerilen sayfa yapısını paylaş.
4. Mutabık kalınan değişiklikleri mevcut Wix tasarımına uygula ve son görünümü gözden geçir.

## İlk inceleme

Kaynak olarak paylaşılan `MRYTECH_Website/index.html` ve yanındaki CSS, JavaScript ve görsel dosyaları incelendi. Sayfa; Türkçe/İngilizce içerik, çözüm filtreleri, depolama hesaplayıcısı ve teklif formuyla kapsamlı bir tek sayfa taslağı sunuyor.

### Öncelikli iyileştirmeler

1. **Teklif formu gerçekten gönderim yapmalı.** Mevcut JavaScript gönderimi engelliyor, kısa bir gecikmenin ardından başarılıymış gibi mesaj veriyor; hiçbir e-posta ya da sunucuya iletim yok. Gerçek bir Wix formu/CRM uç noktası bağlanıp hata ve başarı halleri buna göre gösterilmeli.
2. **Form metni güvenli şekilde işlenmeli.** Kullanıcı adı ve şirket alanları başarı mesajına `innerHTML` ile ekleniyor. Metin olarak eklenmeli ve sunucu tarafında doğrulanmalı.
3. **Kanıtlanabilir teknik iddialar kullanılmalı.** `%75 tasarruf`, `100+ proje`, `sıfır gecikme`, `%99.999 çalışma`, `NDAA uyumluluğu` ve sertifikasyon/garanti ifadeleri üretici dokümanları veya MRYTECH kayıtlarıyla doğrulanmalı; bağlam ve koşulları açıkça yazılmalı.
4. **Dönüşüm akışı sadeleştirilmeli.** İlk ekranda tek bir ana eylem (proje görüşmesi/teklif) belirginleştirilmeli; uzmanlık ve çözüm ayrıntıları bunu desteklemeli. Teknik terimler ilk kez gören satın alma karar vericileri için kısa fayda anlatımlarıyla dengelenmeli.
5. **Güveni somut örneklerle kurmalı.** Uygulanabiliyorsa gerçek proje örnekleri, müşteri/iş ortağı izinli referanslar, ekip yetkinlikleri ve hizmet süreci eklenmeli.
6. **Hesaplayıcının sınırları görünür olmalı.** Çıktının tahmin olduğu, kullanılan bit hızı/kare hızı/codec ve RAID varsayımları açıklanmalı; resmi tasarım/teklif yerine geçmediği belirtilmeli.
7. **Yasal ve erişilebilirlik ayrıntıları tamamlanmalı.** KVKK/gizlilik ve kullanım koşulları bağlantıları gerçek sayfalara gitmeli. Form alanlarında klavye odağı görünürlüğü, hata duyuruları, mobil menü erişilebilirliği ve hareket azaltma tercihi gözden geçirilmeli.

### Gelen materyaller

Kurumsal kimlik rehberi, şirket sunum taslağı, faaliyet belgesi, VIVOTEK 2026 H2 broşürü ve GENETEC tanıtım materyalleri alındı. Kaynaklar arasındaki tutarlılık ve öncelikli web iyileştirmeleri [Materyal ve İçerik İncelemesi](Materyal-ve-Icerik-Incelemesi.md) dosyasında toplandı.

### Uygulama öncesi teyit

- Hangi müşteri/proje adlarının ve logolarının yayımlanmasına izin olduğu
- Güncel GENETEC/VIVOTEK partnerlik statüsü ve kullanılacak onaylı logo dosyaları
- `100+ proje`, tasarruf, uptime, garanti ve 7/24 destek iddialarının dayanakları
- Teklif formunun bağlanacağı Wix Forms, e-posta veya CRM akışı
- Güncel şirket bilgileri ve KVKK/gizlilik sayfasının içeriği

### Kullanıcı kararları

- Web sitesinde referans veya müşteri adı yayımlanmayacak.
- Dayanağı olmayan sayısal ve mutlak vaatlerden kaçınılacak.
- MRYTECH, VIVOTEK ve GENETEC resmi iş ortağıdır ve her iki markanın ürün/çözümleri için tedarik ve destek sunabilir.
- Teklif e-postalarının sabit konusu `MRYTECH Web Teklif Talebi` olacak.

### Uygulanan taslak

Kaynak siteyi `website/` klasörüne kopyalayıp metinleri ve hesaplayıcıyı güncelledim. Teklif formu e-posta taslağı oluşturur; statik sitede sunucu veya Wix Forms bağlantısı olmadığından e-postayı kullanıcı gönderir. OneDrive'daki kaynak dosyalar değiştirilmedi. Bu oturumda Wix düzenleyiciye doğrudan erişim yok.
