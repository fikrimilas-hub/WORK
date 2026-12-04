========================================================================
MRYTECH CRM & MALİYET ANALİZ SİSTEMİ - KULLANIM VE YEDEKLEME KILAVUZU
========================================================================

Bu klasör, MRYTECH Kurumsal CRM ve İthalat Maliyet Yönetim Platformu'nun
tüm çalışma dosyalarını, teklif kayıtlarını ve JSON sistem yedeklerini
güvenli bir şekilde tek çatı altında toplamak amacıyla oluşturulmuştur.

ÖNEMLİ BİLGİ (KAYIT VE VERİTABANI DEPOLAMA YERİ):
-------------------------------------------------
- Tarayıcıda çalışan tek bir HTML dosyası, işletim sistemindeki klasörlere
  sessizce veya arka planda dosya yazamaz.
- Sisteminizin çevrimdışı otomatik kayıtları, tarayıcınızın kendi güvenli
  profil alanında tutulan "IndexedDB" (MRYTECH_CRM_DB) veritabanında saklanır.
- DİKKAT: IndexedDB tarayıcınızın belleğine bağlıdır. Bu nedenle yalnızca bu
  klasörü başka bir bilgisayara taşımak IndexedDB'deki kayıtları otomatik
  taşımaz.
- ÇALIŞMALARINIZI BAŞKA BİLGİSAYARA VEYA YENİ BİR KONUMA TAŞIRKEN:
  Mutlaka "⬇️ Yedek İndir" butonuna basarak aldığınız güncel JSON yedeğini
  "Yedekler/" klasörüne kaydedin; yeni bilgisayarda uygulamayı açtığınızda
  "⬆️ Yedek Yükle" butonuyla bu dosyayı seçerek tüm verilerinizi 1 saniyede
  eksiksiz geri yükleyebilirsiniz!

KLASÖR YAPISI:
--------------
CRM MRYTECH/
  ├── MRYTECH_CRM.html       -> Çalıştırılacak ana uygulama (Çift tıklayarak açabilirsiniz)
  ├── Teklifler/             -> Oluşturulan teklif kayıtları ve PDF çıktıları
  ├── Yedekler/              -> Tarih-saat ve şema sürümü içeren tam JSON sistem yedekleri
  └── README.txt             -> Bu kullanım kılavuzu


GÜVENLİ ÇALIŞMA VE YEDEKLEME AKIŞLARI:
--------------------------------------
1. ÇİFT KATMANLI VE DOĞRULANAN OTOMATİK KAYIT:
   - Sepete ürün eklediğinizde, fiyat/iskonto girdiğinizde veya teklif
     düzenlediğinizde sistem 800 ms sonra otomatik olarak IndexedDB'ye ve
     LocalStorage'a güvenle kaydeder.
   - Her kayıt işlemi depolama katmanında doğrulanır; kota veya yazma hatası
     oluşursa kullanıcıya arayüzde anında bildirim ve yeniden deneme sunulur.
   - Sayfa ilk açıldığında kaydedilmiş önceki bir oturum varsa, otomatik olarak
     üzerine yazmak yerine tespit edilen oturumun tarihini gösterir ve onayınızla
     geri yükler.

2. TEKLİF HAZIRLAMA VE PDF ÇIKTISI:
   - "Müşteri Fiyat Teklifi / Proforma" sekmesinde teklifinizi hazırladıktan sonra:
     * "🖨️ Teklifi PDF Olarak Yazdır / Kaydet (A4)" butonuna bastığınızda,
       tarayıcının yazdırma penceresi açılır.
     * Hedef yazıcı olarak "PDF olarak kaydet"i seçip dosyayı "Teklifler/"
       klasörüne kaydedebilirsiniz.
     * Güvenli akış gereği teklif arşivi ve Pipeline durumu, yalnızca PDF
       çıktısı gerçekten onaylandığında kalıcı olarak kaydedilir ve güncellenir.

3. TEKLİF TAKİP & CRM PIPELINE:
   - Kaydedilen tüm teklifler "Teklif Takip & CRM Pipeline" ekranında listelenir.
   - Tekliflerin durumunu (Bekliyor, Olumlu/Kazanıldı, Olumsuz/Kaybedildi)
     değiştirebilir, kaybedilme nedeni veya takip notu ekleyebilirsiniz.

4. YEDEK ALMA VE GERİ YÜKLEME (JSON):
   - Üst bardaki "⬇️ Yedek İndir" butonu, tüm tekliflerinizi, müşteri bilgilerinizi,
     sepetinizi ve sayaçlarınızı tarih-saat damgalı bir dosya olarak
     ("Yedekler/MRYTECH_CRM_Yedek_YYYY-MM-DD_HHMMSS.json") indirir.
   - "⬆️ Yedek Yükle" butonuyla eski veya yeni yedekleri yükleyebilirsiniz.
   - İçe aktarırken teklif numaralarına göre akıllı birleştirme yapılır; aynı
     teklif mükerrer olarak çoğaltılmaz.
========================================================================
