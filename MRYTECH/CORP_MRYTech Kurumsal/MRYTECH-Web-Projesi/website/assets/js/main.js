/**
 * MRYTECH BİLİŞİM TEKNOLOJİLERİ
 * Resmi Web Sitesi Etkileşim, Çok Dilli (TR / EN) Yönetim
 * ve Dinamik CCTV Mühendislik Hesaplama Motoru
 */

document.addEventListener('DOMContentLoaded', () => {
    initLanguage();
    initNavigation();
    initSolutionFilter();
    initCCTVCalculator();
    initContactForm();
});

/* ==========================================================================
   1. Çok Dilli (TR / EN) Yerelleştirme Sözlüğü & Yönetimi
   ========================================================================== */
const i18nData = {
    tr: {
        page_title: "MRYTECH | Kurumsal Güvenlik Sistemleri",
        page_meta_desc: "MRYTECH, VIVOTEK ve GENETEC resmi iş ortağı olarak kurumsal güvenlik çözümleri için ürün tedariki, projelendirme, kurulum ve teknik destek sağlar.",
        
        // Header
        nav_about: "Hakkımızda",
        nav_brands: "Markalarımız",
        nav_solutions: "Çözümlerimiz",
        nav_calculator: "Hesaplama Aracı",
        nav_verticals: "Sektörler",
        nav_contact: "İletişim",
        btn_quote: "Teklif & Danışmanlık",

        // Hero
        hero_badge: "Kurumsal Güvenlik Sistemleri & Ağ Altyapısı",
        hero_title: 'Kurumsal Güvenlik Sistemleri, <br><span class="gradient-text">Projenize Uygun Çözümler</span>',
        hero_lead: "MRYTECH, <strong>VIVOTEK</strong> ve <strong>GENETEC</strong> resmi iş ortağı olarak her iki markanın ürün ve çözümlerinin tedarikini, projelendirilmesini ve teknik desteğini sağlar. Video gözetim, video yönetimi, kartlı geçiş, plaka tanıma ve bağlantılı güvenlik ihtiyaçları için proje bazlı çalışır.",
        btn_explore: "Çözümlerimizi Keşfedin",
        btn_consult: "Projenizi Danışın",
        trust_label: "Teknoloji Markalarımız",

        // Hero Visual Card
        card_arch_title: "Birleşik Güvenlik Mimarisi",
        stat_projects: "Video ve analitik",
        stat_savings: "Birleşik güvenlik",
        stat_warranty: "Ürün ve lisans tedariki",
        stat_support: "Kurulum ve teknik destek",
        stat_value_video: "CCTV",
        stat_value_vms: "VMS",
        stat_value_supply: "TEDARİK",
        stat_value_support: "DESTEK",
        hero_partner_badge: "RESMİ İŞ ORTAĞI",
        diag_1: "📹 Akıllı IP Kamera & VCA Sensörleri",
        diag_2: "🛡️ Security Center Birleşik VMS Platformu",
        diag_3: "🗄️ Streamvault™ Kurumsal NVR & Depolama",
        diag_4: "Ağ Altyapısı & Depolama",

        // Brands Section
        brands_badge: "Küresel Teknoloji Çözümleri",
        brands_title: "Teknoloji Markalarımız ve Entegre Çözüm Gücümüz",
        brands_desc: "MRYTECH, VIVOTEK ve GENETEC'in resmi iş ortağıdır; her iki markanın ürün ve çözüm portföyü için tedarik ve teknik destek sunar.",
        vvt_tag: "Resmi İş Ortağı",
        vvt_title: "VIVOTEK • Akıllı IP Gözetim Sistemleri",
        vvt_desc: "VIVOTEK'in ürün portföyü IP kameraları, video yönetim sistemlerini ve yerel, bulut ya da hibrit kurulum seçeneklerini kapsar. Mevcut ürün ve özellikler modele göre değişir.",
        vvt_h1: "<strong>IP kameralar:</strong> İç ve dış mekân uygulamalarına yönelik farklı kamera aileleri.",
        vvt_h2: "<strong>Video yönetimi:</strong> VAST Security Station ve VORTEX gibi yerel ve bulut çözümleri.",
        vvt_h3: "<strong>Video analitiği:</strong> Smart VCA ve Deep Search özellikleri desteklenen ürün ve lisanslara bağlıdır.",
        vvt_h4: "<strong>Tedarik ve destek:</strong> Ürün seçimi, lisanslama ve teknik destek proje kapsamına göre planlanır.",
        vvt_btn: "VIVOTEK Çözümlerini İnceleyin →",

        gtc_tag: "Resmi İş Ortağı",
        gtc_title: "GENETEC • Birleşik Güvenlik Platformu (VMS)",
        gtc_desc: "GENETEC Security Center, video yönetimi, kartlı geçiş, plaka tanıma ve olay yönetimi gibi güvenlik işlevlerini ortak bir platformda bir araya getirebilir. Modüller proje ihtiyacına göre seçilir.",
        gtc_h1: "<strong>Omnicast™:</strong> IP video gözetiminin yönetimi ve kayıtların incelenmesi.",
        gtc_h2: "<strong>Synergis™:</strong> Kartlı ve elektronik geçiş kontrolü.",
        gtc_h3: "<strong>AutoVu™:</strong> Otomatik plaka tanıma ve araç iş akışları.",
        gtc_h4: "<strong>Ek çözümler:</strong> Mission Control, Sipelia ve Streamvault ürünleri proje kapsamına göre değerlendirilebilir.",
        gtc_btn: "GENETEC Çözümlerini İnceleyin →",

        // About Section
        about_badge: "Kurumsal Profilimiz",
        about_title: "Elektronik Güvenlik ve Bilişim Altyapısı",
        about_p1: "<strong>MRYTECH Bilişim Teknoloji Ticaret Limited Şirketi</strong>, elektronik güvenlik sistemleri ve bilişim altyapısı alanlarında ürün tedariki, projelendirme, kurulum ve teknik destek hizmetleri sunar.",
        about_p2: "İstanbul merkezli ekibimiz, ihtiyacı ve mevcut altyapıyı değerlendirerek uygun ürün ve çözüm seçeneklerini belirler. Kapsama göre tedarik, kurulum, devreye alma ve satış sonrası teknik destek sağlar.",
        about_stat1: "Resmi İş Ortağı",
        about_stat2_title: "Ürün Portföyü",
        about_stat2: "VIVOTEK & GENETEC",
        values_title: "Temel Değerlerimiz",
        val1_h: "İhtiyaca Göre Tasarım:",
        val1_p: "Kamera kapsamı, kayıt süresi, ağ kapasitesi ve mevcut sistemler proje gereksinimlerine göre değerlendirilir.",
        val2_h: "Ürün ve Sistem Uyumluluğu:",
        val2_p: "Ürün seçimi, ilgili modelin özellikleri ve proje koşulları dikkate alınarak yapılır.",
        val3_h: "Tedarik ve Teknik Destek:",
        val3_p: "VIVOTEK ve GENETEC ürünleri ile çözümlerinin tedarik ve teknik destek süreçlerinde yardımcı oluyoruz.",

        // Solutions Section
        sol_badge: "Teknoloji Portföyümüz",
        sol_title: "Güvenlik Ürünleri ve Çözümleri",
        sol_desc: "VIVOTEK ve GENETEC'in tüm ürün ve çözümleri için tedarik ve destek sunuyoruz. Aşağıda ürün ailelerinden bazı örnekler yer alıyor; uygun seçenek proje gereksinimlerine göre belirlenir.",
        filter_all: "Tüm Çözümler",
        filter_genetec: "GENETEC Çözümleri",
        filter_vivotek: "VIVOTEK Çözümleri",
        filter_storage: "Depolama & Altyapı",

        sol1_title: "Security Center Omnicast™ (Birleşik VMS)",
        sol1_desc: "IP video kameralarının izlenmesi, kaydı ve yönetimi için Security Center video yönetimi çözümü.",
        sol1_f1: "Mevcut kamera uyumluluğu proje öncesinde kontrol edilir",
        sol1_f2: "Harita tabanlı izleme seçenekleri proje ve lisans kapsamına göre değerlendirilir",
        sol1_f3: "Yedeklilik seçenekleri sistem tasarımına göre planlanır",

        sol2_title: "Security Center Synergis™ (Geçiş Kontrol)",
        sol2_desc: "Bina ve tesislerde kapı geçiş yetkilerinin yönetimi için GENETEC Synergis çözümü.",
        sol2_f1: "Desteklenen kontrol donanımları proje öncesinde değerlendirilir",
        sol2_f2: "Kart okuyucu ve kimlik bilgisi seçenekleri ihtiyaca göre belirlenir",
        sol2_f3: "Geçiş olayları uygun video ve güvenlik iş akışlarıyla ilişkilendirilebilir",

        sol3_title: "Security Center AutoVu™ (Plaka Tanıma - ALPR)",
        sol3_desc: "Tesis, otopark ve yol uygulamalarında araç plakalarının okunması ve ilgili iş akışlarının yönetimi için GENETEC AutoVu.",
        sol3_f1: "Okuma performansı kamera, lens, hız ve saha koşullarına bağlıdır",
        sol3_f2: "Araç listeleri ve uyarı iş akışları yapılandırılabilir",
        sol3_f3: "Otopark ve bariyer sistemleriyle entegrasyon proje kapsamında değerlendirilir",

        sol4_title: "Streamvault™ (Siber Güvenlikli Sunucu & Depolama)",
        sol4_desc: "GENETEC yazılımlarıyla kullanılmak üzere sunulan Streamvault sunucu ve kayıt çözümleri.",
        sol4_f1: "Donanım seçenekleri kurulum ve kapasite gereksinimine göre belirlenir",
        sol4_f2: "Kayıt süresi ve saklama kapasitesi proje koşullarına göre boyutlandırılır",
        sol4_f3: "Ürün desteği ve garanti koşulları seçilen modele göre değişir",

        sol5_title: "Mission Control™ & Sipelia™ (Vaka & İletişim)",
        sol5_desc: "Mission Control olay ve müdahale akışlarının yönetimine, Sipelia ise IP tabanlı sesli iletişime yönelik GENETEC çözümleridir.",
        sol5_f1: "Olay yönetimi iş akışları kurumun süreçlerine göre yapılandırılır",
        sol5_f2: "Sesli iletişim ve sistem entegrasyonları desteklenen bileşenlere bağlıdır",
        sol5_f3: "Uygunluk ve kapsam proje keşfinde değerlendirilir",

        sol6_title: "Security Center SaaS & Stratocast™ (Bulut Güvenlik)",
        sol6_desc: "GENETEC'in bulut tabanlı ve hibrit güvenlik çözümleri, uygun ürün ve mimariye göre sunulabilir.",
        sol6_f1: "Kurulum modeli bulut, yerel altyapı veya hibrit seçeneklere göre belirlenir",
        sol6_f2: "Uzak lokasyonlar merkezi yönetim mimarisine dahil edilebilir",
        sol6_f3: "Özellikler, abonelikler ve saklama seçenekleri ürüne göre değişir",

        sol7_title: "VIVOTEK IP Kamera Ailesi (Bullet, Dome, PTZ)",
        sol7_desc: "VIVOTEK'in iç ve dış mekân uygulamalarına yönelik IP kamera aileleri; çözünürlük, optik ve çevresel koruma özellikleri modele göre değişir.",
        sol7_f1: "Düşük ışık ve geniş dinamik aralık özellikleri modele göre sunulur",
        sol7_f2: "Termal ve panoramik kamera seçenekleri ürün ailesine göre değişir",
        sol7_f3: "Sertifika ve koruma sınıfları seçilen modelin teknik dokümanından doğrulanır",

        sol8_title: "Smart VCA & Deep Search (Yapay Zekâ Analitiği)",
        sol8_desc: "VIVOTEK'in desteklenen kamera ve yazılım çözümlerindeki video analitiği, arama ve olay algılama özellikleri.",
        sol8_f1: "Deep Search özellikleri desteklenen kamera ve platformlara bağlıdır",
        sol8_f2: "Kişi ve araç niteliklerine göre arama seçenekleri ürüne göre değişir",
        sol8_f3: "Analitik işleminin kamera veya sunucu üzerinde çalışması seçilen çözüme bağlıdır",

        sol9_title: "Smart Stream III & Kurumsal RAID Depolama",
        sol9_desc: "Video sıkıştırma, kayıt sunucusu ve disk altyapısı; kamera ayarları, kayıt süresi ve ağ gereksinimlerine göre birlikte planlanır.",
        sol9_f1: "Kodek ve bit hızı seçimi görüntü ihtiyacı ile depolama kapasitesine göre yapılır",
        sol9_f2: "RAID ve disk seçenekleri kayıt hedeflerine göre boyutlandırılır",
        sol9_f3: "Ağ kapasitesi kamera sayısı, bit hızı ve eş zamanlı izleme ihtiyacına göre hesaplanır",
        official_product_link: "Resmi ürün sayfası ↗",

        // Calculator Section
        calc_badge: "Mühendislik Aracı",
        calc_title: "CCTV Depolama & Bant Genişliği Hesaplayıcı",
        calc_desc: "Aynı kayıt süresinde gereken HDD adedini ve aynı disk grubuyla elde edilebilecek yaklaşık kayıt süresini H.264, H.265 ve VIVOTEK Smart Stream III profilleri arasında karşılaştırın.",
        calc_lbl_cams: "Toplam Kamera Sayısı:",
        calc_lbl_days: "Kayıt Süresi:",
        calc_profiles_title: "Kamera başına bit hızı",
        calc_example_tag: "Örnek değerler · düzenleyin",
        calc_h264_label: "H.264 referans profili (Mbps)",
        calc_h265_label: "H.265 profili (Mbps)",
        calc_smart_label: "VIVOTEK H.265 + Smart Stream III (Mbps)",
        calc_disk_size_label: "Disk kapasitesi (TB)",
        calc_disk_count_label: "Mevcut HDD adedi",
        calc_assumptions: "Örnek bit hızları yalnızca karşılaştırma içindir. VIVOTEK'in bazı ürün/sahne örneklerinde H.265 + Smart Stream III ile H.264'e kıyasla %90'dan fazla bant genişliği ve depolama tasarrufu bildirilir; gerçek değer sahneye ve ayarlara bağlıdır. RAID, yedek disk ve formatlama payı dahil değildir.",
        calc_source_link: "VIVOTEK teknik örneğini görüntüle ↗",
        calc_res_title: "Depolama profili karşılaştırması",
        calc_badge_live: "CANLI HESAP",
        calc_h264_title: "H.264",
        calc_h265_title: "H.265",
        calc_smart_title: "H.265 + Smart Stream III",
        calc_smart_tag: "VIVOTEK SMART STREAM III",
        calc_row_bitrate: "Bit hızı / kamera",
        calc_row_throughput: "Kayıt bant genişliği",
        calc_row_disks: "Hedef süre için HDD",
        calc_row_retention: "Bu disk grubuyla kayıt",
        calc_reference_label: "Referans",
        calc_less_storage: "daha az kapasite",
        calc_more_storage: "daha fazla kapasite",
        calc_capacity_note: "ondalık TB",
        calc_btn_quote: "Bu Hesap İçin Teklif İsteyin →",
        calc_unit_cams: "Adet",
        calc_unit_days: "Gün",

        // Verticals Section
        vert_badge: "Uygulama Alanları",
        vert_title: "Uygulama Alanları",
        vert_desc: "Uygun ürün ve sistem mimarisi; tesisin kullanım amacı, saha koşulları ve teknik gereksinimlerine göre belirlenir.",
        vert1_h: "Havacılık & Ulaşım",
        vert1_p: "Terminaller, istasyonlar ve ulaşım tesisleri için video izleme, geçiş kontrolü ve ilgili sistem entegrasyonları.",
        vert2_h: "Kritik Altyapı & Enerji",
        vert2_p: "Enerji ve altyapı tesisleri için çevre izleme, kamera, ağ ve güvenlik sistemlerinin proje koşullarına göre planlanması.",
        vert3_h: "Kamu & Kent Güvenliği",
        vert3_p: "Kamu binaları ve yerleşkeler için merkezi video yönetimi, geçiş kontrolü ve plaka tanıma seçenekleri.",
        vert4_h: "Endüstri & Lojistik",
        vert4_p: "Üretim ve lojistik tesisleri için kamera, geçiş kontrolü, yangın algılama ve ağ altyapısı çözümleri.",

        // Why Us Section
        why_badge: "Neden MRYTECH?",
        why_title: "Çalışma Yaklaşımımız",
        why_desc: "Ürün ve sistem seçimini saha koşulları ve proje gereksinimlerine göre ele alıyoruz.",
        why1_h: "Proje Gereksinimlerinin Değerlendirilmesi",
        why1_p: "Kamera kapsamı, kayıt süresi, ağ kapasitesi ve mevcut sistemler proje gereksinimlerine göre incelenir.",
        why2_h: "Resmi İş Ortaklıkları",
        why2_p: "VIVOTEK ve GENETEC'in ürün ve çözüm portföyleri için tedarik ve teknik destek sağlıyoruz.",
        why3_h: "Kurulum ve Teknik Destek",
        why3_p: "Proje kapsamına göre sistem kurulumu, devreye alma ve satış sonrası teknik destek sunuyoruz.",

        // Contact Section
        contact_badge: "Bize Ulaşın",
        contact_title: "Projenizi Birlikte Planlayalım",
        contact_desc: "Ürün tedariği, çözüm seçimi, projelendirme ve teknik destek hakkında görüşmek için bize ulaşın.",
        contact_company_title: "MRYTECH Bilişim Teknolojileri",
        contact_company_intro: "Elektronik güvenlik sistemleri ve bilişim altyapısı için ürün tedariki ve proje desteği.",
        contact_addr_lbl: "Merkez Ofis Adresi",
        contact_email_lbl: "Kurumsal E-posta",
        contact_web_lbl: "Web Sitesi",
        contact_tax_lbl: "Vergi Dairesi & VKN",
        qr_title: "Hızlı Kartvizit & İletişim",
        qr_desc: "MRYTECH iletişim bilgilerini rehberinize ekleyin.",
        vcard_download: "Rehbere ekle",
        form_title: "Proje & Teklif Talep Formu",
        form_desc: "Form, e-posta uygulamanızda MRYTECH Web Teklif Talebi konulu bir taslak hazırlar. Talebin iletilmesi için taslağı kontrol edip göndermeniz gerekir.",
        form_lbl_name: "Adınız Soyadınız *",
        form_lbl_company: "Firma / Kurum Ünvanı *",
        form_lbl_email: "E-posta Adresiniz *",
        form_lbl_phone: "Telefon Numaranız",
        form_lbl_solution: "İlgilenilen Çözüm / Marka *",
        form_lbl_msg: "Proje Açıklaması ve Notlarınız",
        btn_submit_quote: "E-posta Taslağını Hazırla",
        opt_all: "VIVOTEK & GENETEC (Komple Entegre Sistem)",
        opt_vvt: "VIVOTEK (IP Kameralar, NVR, Smart VCA)",
        opt_gtc: "GENETEC (Security Center VMS, Kartlı Geçiş, ALPR)",
        opt_sv: "Genetec Streamvault & Depolama Sunucuları",
        opt_consult: "Projelendirme ve teknik danışmanlık",
        opt_other: "Diğer VIVOTEK / GENETEC ürün veya çözümü",

        // Placeholders
        form_ph_name: "Örn: Ahmet Yılmaz",
        form_ph_company: "Örn: Sistem A.Ş.",
        form_ph_email: "ahmet@sirketiniz.com",
        form_ph_phone: "+90 (5XX) XXX XX XX",
        form_ph_msg: "Kamera sayısı, kayıt süresi, proje lokasyonu veya sormak istediğiniz detayları belirtiniz...",

        // Footer
        footer_desc: "MRYTECH, VIVOTEK ve GENETEC resmi iş ortağı olarak ürün ve çözümleri için tedarik ve teknik destek sunar.",
        footer_col2_title: "Teknoloji Markalarımız",
        footer_col3_title: "Hızlı Menü",
        footer_col4_title: "Müşteri & Destek",
        footer_hours: "Çalışma Saatleri: Hafta içi 09:00 - 18:00",
        btn_rma: "RMA & Servis Talebi",
        footer_copyright: "© 2026 MRYTECH Bilişim Teknoloji Ticaret Limited Şirketi. Tüm hakları saklıdır.",
        footer_kvkk: "KVKK ve Gizlilik Politikası",
        footer_terms: "Kullanım Koşulları",
        footer_top: "Yukarı Çık ↑"
    },

    en: {
        page_title: "MRYTECH | Enterprise Security Systems",
        page_meta_desc: "MRYTECH is an official VIVOTEK and GENETEC partner, providing product supply, project planning, installation, and technical support for enterprise security solutions.",
        
        // Header
        nav_about: "About Us",
        nav_brands: "Brands",
        nav_solutions: "Solutions",
        nav_calculator: "Storage Calculator",
        nav_verticals: "Verticals",
        nav_contact: "Contact",
        btn_quote: "Get a Quote",

        // Hero
        hero_badge: "Enterprise Security Systems & Network Infrastructure",
        hero_title: 'Enterprise Security Systems, <br><span class="gradient-text">Planned for Your Project</span>',
        hero_lead: "As an official partner of <strong>VIVOTEK</strong> and <strong>GENETEC</strong>, MRYTECH supplies and supports both brands' products and solutions. We work on project requirements across video surveillance, video management, access control, license plate recognition, and connected security systems.",
        btn_explore: "Explore Solutions",
        btn_consult: "Consult Your Project",
        trust_label: "Our Technology Brands",

        // Hero Visual Card
        card_arch_title: "Unified Security Architecture",
        stat_projects: "Video & analytics",
        stat_savings: "Unified security",
        stat_warranty: "Products & licenses",
        stat_support: "Installation & support",
        stat_value_video: "CCTV",
        stat_value_vms: "VMS",
        stat_value_supply: "SUPPLY",
        stat_value_support: "SUPPORT",
        hero_partner_badge: "OFFICIAL PARTNER",
        diag_1: "📹 Smart IP Cameras & VCA Sensors",
        diag_2: "🛡️ Security Center Unified VMS Platform",
        diag_3: "🗄️ Streamvault™ Turnkey Security & Storage",
        diag_4: "Network Infrastructure & Storage",

        // Brands Section
        brands_badge: "Global Technology Solutions",
        brands_title: "Our Brands and Integrated Solutions",
        brands_desc: "MRYTECH is an official partner of VIVOTEK and GENETEC, supplying and supporting both brands' product and solution portfolios.",
        vvt_tag: "Official Partner",
        vvt_title: "VIVOTEK • Intelligent IP Surveillance Systems",
        vvt_desc: "VIVOTEK's portfolio includes IP cameras, video management systems, and on-premises, cloud, and hybrid deployment options. Available products and features vary by model.",
        vvt_h1: "<strong>IP cameras:</strong> Camera families for a range of indoor and outdoor applications.",
        vvt_h2: "<strong>Video management:</strong> On-premises and cloud solutions such as VAST Security Station and VORTEX.",
        vvt_h3: "<strong>Video analytics:</strong> Smart VCA and Deep Search features depend on supported products and licenses.",
        vvt_h4: "<strong>Supply and support:</strong> Product selection, licensing, and technical support are scoped to each project.",
        vvt_btn: "Explore VIVOTEK Solutions →",

        gtc_tag: "Official Partner",
        gtc_title: "GENETEC • Unified Security Platform (VMS)",
        gtc_desc: "GENETEC Security Center can bring together video management, access control, license plate recognition, and incident management on a shared platform. Modules are selected for each project's requirements.",
        gtc_h1: "<strong>Omnicast™:</strong> Management of IP video surveillance and review of recordings.",
        gtc_h2: "<strong>Synergis™:</strong> Card-based and electronic access control.",
        gtc_h3: "<strong>AutoVu™:</strong> Automatic license plate recognition and vehicle workflows.",
        gtc_h4: "<strong>Additional solutions:</strong> Mission Control, Sipelia, and Streamvault can be considered for the project scope.",
        gtc_btn: "Explore GENETEC Solutions →",

        // About Section
        about_badge: "Corporate Profile",
        about_title: "Electronic Security and IT Infrastructure",
        about_p1: "<strong>MRYTECH Bilişim Teknoloji Ticaret Limited Şirketi</strong> supplies, plans, installs, and supports electronic security systems and IT infrastructure.",
        about_p2: "Based in Istanbul, our team reviews project requirements and existing infrastructure to identify suitable products and solutions. Depending on scope, we provide supply, installation, commissioning, and after-sales technical support.",
        about_stat1: "Official Partner",
        about_stat2_title: "Product Portfolio",
        about_stat2: "VIVOTEK & GENETEC",
        values_title: "Our Core Principles",
        val1_h: "Project-Based Design:",
        val1_p: "Camera coverage, retention, network capacity, and existing systems are reviewed against project requirements.",
        val2_h: "Product and System Compatibility:",
        val2_p: "Product selection takes the relevant model's capabilities and project conditions into account.",
        val3_h: "Supply and Technical Support:",
        val3_p: "We support the supply and technical support process for VIVOTEK and GENETEC products and solutions.",

        // Solutions Section
        sol_badge: "Technology Portfolio",
        sol_title: "Security Products & Solutions",
        sol_desc: "We supply and support the full VIVOTEK and GENETEC product and solution portfolios. The examples below highlight selected product families; suitable options depend on project requirements.",
        filter_all: "All Solutions",
        filter_genetec: "GENETEC Solutions",
        filter_vivotek: "VIVOTEK Solutions",
        filter_storage: "Storage & Infrastructure",

        sol1_title: "Security Center Omnicast™ (Unified VMS)",
        sol1_desc: "Security Center video management for monitoring, recording, and managing IP video cameras.",
        sol1_f1: "Existing camera compatibility is checked before the project",
        sol1_f2: "Map-based monitoring options depend on project and license scope",
        sol1_f3: "Redundancy options are planned as part of system design",

        sol2_title: "Security Center Synergis™ (Access Control)",
        sol2_desc: "GENETEC Synergis manages access permissions for doors and other controlled entry points.",
        sol2_f1: "Supported access control hardware is reviewed before deployment",
        sol2_f2: "Card readers and credential options are selected for the project",
        sol2_f3: "Access events can be associated with video and security workflows where supported",

        sol3_title: "Security Center AutoVu™ (License Plate Recognition)",
        sol3_desc: "GENETEC AutoVu supports license plate recognition and related vehicle workflows at sites, parking facilities, and roads.",
        sol3_f1: "Recognition performance depends on cameras, lenses, speed, and site conditions",
        sol3_f2: "Vehicle lists and alert workflows can be configured",
        sol3_f3: "Parking and barrier integrations are evaluated within the project scope",

        sol4_title: "Streamvault™ (Cyber-Hardened Storage & Appliances)",
        sol4_desc: "Streamvault server and recording solutions offered for use with GENETEC software.",
        sol4_f1: "Hardware options are selected for installation and capacity requirements",
        sol4_f2: "Retention and storage capacity are sized for project conditions",
        sol4_f3: "Product support and warranty terms vary by model",

        sol5_title: "Mission Control™ & Sipelia™ (Incident & Comms)",
        sol5_desc: "Mission Control supports incident and response workflow management; Sipelia provides IP-based communications.",
        sol5_f1: "Incident workflows are configured around an organization's processes",
        sol5_f2: "Voice communication and system integrations depend on supported components",
        sol5_f3: "Suitability and scope are reviewed during project discovery",

        sol6_title: "Security Center SaaS & Stratocast™ (Cloud Security)",
        sol6_desc: "GENETEC cloud-based and hybrid security solutions can be supplied for suitable products and architectures.",
        sol6_f1: "Deployment can use cloud, local infrastructure, or a hybrid model",
        sol6_f2: "Remote locations can be included in a centralized management design",
        sol6_f3: "Features, subscriptions, and retention options vary by product",

        sol7_title: "VIVOTEK IP Camera Family (Bullet, Dome, PTZ)",
        sol7_desc: "VIVOTEK IP camera families serve indoor and outdoor applications; resolution, optics, and environmental protection vary by model.",
        sol7_f1: "Low-light and wide dynamic range features are available on selected models",
        sol7_f2: "Thermal and panoramic options vary across product families",
        sol7_f3: "Certifications and protection ratings should be checked in the selected model's specifications",

        sol8_title: "Smart VCA & Deep Search (AI Video Analytics)",
        sol8_desc: "Video analytics, search, and event detection features are available in supported VIVOTEK cameras and software solutions.",
        sol8_f1: "Deep Search capabilities depend on supported cameras and platforms",
        sol8_f2: "Search by person and vehicle attributes varies by product",
        sol8_f3: "Analytics can run on cameras or servers, depending on the selected solution",

        sol9_title: "Smart Stream III & Enterprise Storage",
        sol9_desc: "Video compression, recording servers, and storage are planned together around camera settings, retention, and network requirements.",
        sol9_f1: "Codec and bitrate are selected for image requirements and storage capacity",
        sol9_f2: "RAID and disk options are sized for recording objectives",
        sol9_f3: "Network capacity is planned around camera count, bitrate, and concurrent viewing",
        official_product_link: "Official product page ↗",

        // Calculator Section
        calc_badge: "Engineering Tool",
        calc_title: "CCTV Storage & Bandwidth Calculator",
        calc_desc: "Compare the HDD count needed for a target retention period and the recording time available from the same disk set.",
        calc_lbl_cams: "Total Camera Count:",
        calc_lbl_days: "Retention Period:",
        calc_profiles_title: "Bitrate per camera",
        calc_example_tag: "Example values · edit these",
        calc_h264_label: "H.264 reference profile (Mbps)",
        calc_h265_label: "H.265 profile (Mbps)",
        calc_smart_label: "VIVOTEK H.265 + Smart Stream III (Mbps)",
        calc_disk_size_label: "Disk capacity (TB)",
        calc_disk_count_label: "Available HDD count",
        calc_assumptions: "Example bitrates are for comparison only. VIVOTEK reports over 90% bandwidth and storage savings for some product/scene examples using H.265 + Smart Stream III compared with H.264; actual results depend on the scene and settings. RAID, spare disks, and formatting overhead are excluded.",
        calc_source_link: "View VIVOTEK technical example ↗",
        calc_res_title: "Storage profile comparison",
        calc_badge_live: "LIVE CALCULATION",
        calc_h264_title: "H.264",
        calc_h265_title: "H.265",
        calc_smart_title: "H.265 + Smart Stream III",
        calc_smart_tag: "VIVOTEK SMART STREAM III",
        calc_row_bitrate: "Bitrate / camera",
        calc_row_throughput: "Recording bandwidth",
        calc_row_disks: "HDDs for target period",
        calc_row_retention: "Retention on this disk set",
        calc_reference_label: "Reference",
        calc_less_storage: "less capacity",
        calc_more_storage: "more capacity",
        calc_capacity_note: "decimal TB",
        calc_btn_quote: "Request a Quote for This Estimate →",
        calc_unit_cams: "Units",
        calc_unit_days: "Days",

        // Verticals Section
        vert_badge: "Target Sectors",
        vert_title: "Applications",
        vert_desc: "Suitable products and system architecture depend on site use, conditions, and technical requirements.",
        vert1_h: "Aviation & Transportation",
        vert1_p: "Video monitoring, access control, and related system integrations for terminals, stations, and transport facilities.",
        vert2_h: "Critical Infrastructure & Energy",
        vert2_p: "Planning of perimeter monitoring, camera, network, and security systems for energy and infrastructure sites.",
        vert3_h: "Public & Municipal Safety",
        vert3_p: "Centralized video management, access control, and license plate recognition options for public buildings and campuses.",
        vert4_h: "Industrial & Logistics Hubs",
        vert4_p: "Camera, access control, fire detection, and network infrastructure solutions for manufacturing and logistics sites.",

        // Why Us Section
        why_badge: "Why MRYTECH?",
        why_title: "How We Work",
        why_desc: "Product and system selection is based on site conditions and project requirements.",
        why1_h: "Project Requirements",
        why1_p: "Camera coverage, recording duration, network capacity, and existing systems are reviewed against project requirements.",
        why2_h: "Official Partnerships",
        why2_p: "We supply and support products and solutions across the VIVOTEK and GENETEC portfolios.",
        why3_h: "Installation and Technical Support",
        why3_p: "Depending on project scope, we provide system installation, commissioning, and after-sales technical support.",

        // Contact Section
        contact_badge: "Contact Us",
        contact_title: "Let's Plan Your Security Project Together",
        contact_desc: "Contact us to discuss product supply, solution selection, project planning, and technical support.",
        contact_company_title: "MRYTECH Information Technologies",
        contact_company_intro: "Product supply and project support for electronic security systems and IT infrastructure.",
        contact_addr_lbl: "Headquarters Address",
        contact_email_lbl: "Corporate Email",
        contact_web_lbl: "Official Website",
        contact_tax_lbl: "Tax Office & Registration",
        qr_title: "Quick Digital Contact Card",
        qr_desc: "Add MRYTECH contact details to your address book.",
        vcard_download: "Add to contacts",
        form_title: "Project & Quote Inquiry Form",
        form_desc: "The form prepares a draft in your email app with the subject MRYTECH Web Teklif Talebi. Review and send the draft to submit your request.",
        form_lbl_name: "Full Name *",
        form_lbl_company: "Company / Organization *",
        form_lbl_email: "Corporate Email *",
        form_lbl_phone: "Phone Number",
        form_lbl_solution: "Area of Interest / Brand *",
        form_lbl_msg: "Project Details and Notes",
        btn_submit_quote: "Prepare Email Draft",
        opt_all: "VIVOTEK & GENETEC (Complete Unified System)",
        opt_vvt: "VIVOTEK (IP Cameras, NVR, Smart VCA)",
        opt_gtc: "GENETEC (Security Center VMS, Access Control, ALPR)",
        opt_sv: "Genetec Streamvault & Enterprise Storage",
        opt_consult: "Project planning and technical consulting",
        opt_other: "Other VIVOTEK / GENETEC product or solution",

        // Placeholders
        form_ph_name: "e.g. John Doe",
        form_ph_company: "e.g. Systems Corp.",
        form_ph_email: "john@yourcompany.com",
        form_ph_phone: "+90 (5XX) XXX XX XX",
        form_ph_msg: "Please describe camera count, recording days, project location, or specific requirements...",

        // Footer
        footer_desc: "MRYTECH is an official VIVOTEK and GENETEC partner, providing product supply and technical support for their products and solutions.",
        footer_col2_title: "Technology Brands",
        footer_col3_title: "Quick Links",
        footer_col4_title: "Customer Support",
        footer_hours: "Office Hours: Weekdays 09:00 - 18:00 (GMT+3)",
        btn_rma: "RMA & Technical Support",
        footer_copyright: "© 2026 MRYTECH Information Technology Trade Ltd. Co. All rights reserved.",
        footer_kvkk: "Privacy Policy & GDPR",
        footer_terms: "Terms of Service",
        footer_top: "Back to Top ↑"
    }
};

let currentLang = 'tr';

function initLanguage() {
    // 1. URL parametresi veya LocalStorage'dan dil seç
    const urlParams = new URLSearchParams(window.location.search);
    const paramLang = urlParams.get('lang');
    const storedLang = localStorage.getItem('mry_lang');

    if (paramLang && (paramLang === 'en' || paramLang === 'tr')) {
        currentLang = paramLang;
    } else if (storedLang && (storedLang === 'en' || storedLang === 'tr')) {
        currentLang = storedLang;
    }

    applyLanguage(currentLang);

    // 2. Buton tıklama dinleyicileri
    const langBtns = document.querySelectorAll('.lang-btn');
    langBtns.forEach(btn => {
        btn.addEventListener('click', () => {
            const selectedLang = btn.getAttribute('data-lang');
            if (selectedLang !== currentLang) {
                currentLang = selectedLang;
                localStorage.setItem('mry_lang', currentLang);
                applyLanguage(currentLang);
            }
        });
    });
}

function applyLanguage(lang) {
    document.documentElement.lang = lang;
    const dict = i18nData[lang] || i18nData.tr;

    // Sayfa Başlığı ve Meta
    if (dict.page_title) {
        document.title = dict.page_title;
    }
    const metaDesc = document.getElementById('pageMetaDesc');
    if (metaDesc && dict.page_meta_desc) {
        metaDesc.setAttribute('content', dict.page_meta_desc);
    }

    // data-i18n Metinleri
    document.querySelectorAll('[data-i18n]').forEach(el => {
        const key = el.getAttribute('data-i18n');
        if (dict[key] !== undefined) {
            el.innerHTML = dict[key];
        }
    });

    // data-i18n-ph Placeholder'lar
    document.querySelectorAll('[data-i18n-ph]').forEach(el => {
        const key = el.getAttribute('data-i18n-ph');
        if (dict[key] !== undefined) {
            el.setAttribute('placeholder', dict[key]);
        }
    });

    // Dil Düğmelerinin Aktiflik Durumu
    document.querySelectorAll('.lang-btn').forEach(btn => {
        if (btn.getAttribute('data-lang') === lang) {
            btn.classList.add('active');
        } else {
            btn.classList.remove('active');
        }
    });

    // Hesaplama Aracı Etiketlerini Güncelle
    if (window.updateCalculatorLabels) {
        window.updateCalculatorLabels();
    }
}

/* ==========================================================================
   2. Navigasyon & Scroll Yönetimi
   ========================================================================== */
function initNavigation() {
    const header = document.querySelector('.site-header');
    const navLinks = document.querySelectorAll('.nav-link');
    const mobileBtn = document.querySelector('.mobile-menu-btn');
    const navMenu = document.querySelector('.nav-links');

    // Scroll Navbar Gölgelendirme
    window.addEventListener('scroll', () => {
        if (window.scrollY > 40) {
            header.classList.add('scrolled');
        } else {
            header.classList.remove('scrolled');
        }
        updateActiveNavLink();
    });

    // Mobil Menü Aç/Kapat
    if (mobileBtn && navMenu) {
        mobileBtn.addEventListener('click', () => {
            const isOpened = navMenu.classList.toggle('mobile-open');
            mobileBtn.setAttribute('aria-expanded', isOpened);
            mobileBtn.innerHTML = isOpened ? '✕' : '☰';
        });

        navLinks.forEach(link => {
            link.addEventListener('click', () => {
                navMenu.classList.remove('mobile-open');
                mobileBtn.innerHTML = '☰';
            });
        });
    }

    // ScrollSpy (Aktif Bölüm Belirleme)
    function updateActiveNavLink() {
        const sections = document.querySelectorAll('section[id]');
        const scrollPosition = window.scrollY + 120;

        sections.forEach(section => {
            const top = section.offsetTop;
            const height = section.offsetHeight;
            const id = section.getAttribute('id');

            if (scrollPosition >= top && scrollPosition < top + height) {
                navLinks.forEach(link => {
                    link.classList.remove('active');
                    if (link.getAttribute('href') === `#${id}`) {
                        link.classList.add('active');
                    }
                });
            }
        });
    }
}

/* ==========================================================================
   3. Çözüm Kartları Marka Filtresi (VIVOTEK / GENETEC / DEPOLAMA / TÜMÜ)
   ========================================================================== */
function initSolutionFilter() {
    const filterBtns = document.querySelectorAll('.filter-btn');
    const cards = document.querySelectorAll('.solution-card');

    filterBtns.forEach(btn => {
        btn.addEventListener('click', () => {
            filterBtns.forEach(b => b.classList.remove('active'));
            btn.classList.add('active');

            const filterValue = btn.getAttribute('data-filter');

            cards.forEach(card => {
                const category = card.getAttribute('data-category') || '';
                const categories = category.split(' ');

                if (filterValue === 'all' || categories.includes(filterValue)) {
                    card.style.display = 'flex';
                    setTimeout(() => {
                        card.style.opacity = '1';
                        card.style.transform = 'translateY(0)';
                    }, 50);
                } else {
                    card.style.opacity = '0';
                    card.style.transform = 'translateY(10px)';
                    setTimeout(() => {
                        card.style.display = 'none';
                    }, 200);
                }
            });
        });
    });
}

/* ==========================================================================
   4. İnteraktif CCTV Depolama & Bant Genişliği Hesaplayıcı
      (VIVOTEK Smart Stream III & H.265 Optimizasyon Formülleri)
   ========================================================================== */
function initCCTVCalculator() {
    const camSlider = document.getElementById('calcCamCount');
    const camValDisplay = document.getElementById('calcCamVal');
    const daysSlider = document.getElementById('calcDaysCount');
    const daysValDisplay = document.getElementById('calcDaysVal');
    const diskInput = document.getElementById('calcDiskSize');
    const diskCountInput = document.getElementById('calcDiskCount');
    const profiles = [
        { input: 'calcBitrateH264', storage: 'outStorageH264', rate: 'outRateH264', throughput: 'outThroughputH264', disks: 'outDisksH264', retention: 'outRetentionH264', saving: 'savingH264', bar: 'barH264' },
        { input: 'calcBitrateH265', storage: 'outStorageH265', rate: 'outRateH265', throughput: 'outThroughputH265', disks: 'outDisksH265', retention: 'outRetentionH265', saving: 'savingH265', bar: 'barH265' },
        { input: 'calcBitrateSmart', storage: 'outStorageSmart', rate: 'outRateSmart', throughput: 'outThroughputSmart', disks: 'outDisksSmart', retention: 'outRetentionSmart', saving: 'savingSmart', bar: 'barSmart' }
    ];

    if (!camSlider || !daysSlider || !diskInput || !diskCountInput || profiles.some(profile => !document.getElementById(profile.input))) return;

    function recalculate() {
        const camCount = parseInt(camSlider.value, 10);
        const days = parseInt(daysSlider.value, 10);
        const diskCapacity = diskInput.valueAsNumber;
        const diskCount = diskCountInput.valueAsNumber;
        const bitrates = profiles.map(profile => document.getElementById(profile.input).valueAsNumber);
        const dict = i18nData[currentLang] || i18nData.tr;
        const camUnit = dict.calc_unit_cams || 'Adet';
        const daysUnit = dict.calc_unit_days || 'Gün';
        const locale = currentLang === 'en' ? 'en-US' : 'tr-TR';
        const number = (value, digits = 2) => new Intl.NumberFormat(locale, { maximumFractionDigits: digits }).format(value);

        camValDisplay.textContent = `${camCount} ${camUnit}`;
        daysValDisplay.textContent = `${days} ${daysUnit}`;

        if (bitrates.some(rate => !Number.isFinite(rate) || rate < 0.1 || rate > 64) || !Number.isFinite(diskCapacity) || diskCapacity <= 0 || !Number.isInteger(diskCount) || diskCount < 1) {
            profiles.forEach(profile => {
                ['storage', 'rate', 'throughput', 'disks', 'retention'].forEach(field => {
                    document.getElementById(profile[field]).textContent = '—';
                });
                document.getElementById(profile.saving).textContent = '—';
                document.getElementById(profile.bar).style.width = '0%';
            });
            return;
        }

        const results = bitrates.map(rate => ({
            rate,
            throughput: rate * camCount,
            storage: (rate * camCount * days * 86_400) / 8_000_000,
            retention: (diskCapacity * diskCount * 8_000_000) / (rate * camCount * 86_400)
        }));
        const maxRate = Math.max(...bitrates);
        const baselineStorage = results[0].storage;
        results.forEach((result, index) => {
            const profile = profiles[index];
            document.getElementById(profile.storage).textContent = `${number(result.storage)} TB`;
            document.getElementById(profile.rate).textContent = `${number(result.rate, 1)} Mbps`;
            document.getElementById(profile.throughput).textContent = `${number(result.throughput, 1)} Mbps`;
            document.getElementById(profile.disks).textContent = number(Math.ceil(result.storage / diskCapacity), 0);
            document.getElementById(profile.retention).textContent = `${number(result.retention, 1)} ${dict.calc_unit_days}`;
            document.getElementById(profile.bar).style.width = `${(result.rate / maxRate) * 100}%`;

            if (index === 0) {
                document.getElementById(profile.saving).textContent = dict.calc_reference_label;
            } else {
                const difference = ((baselineStorage - result.storage) / baselineStorage) * 100;
                const label = difference >= 0 ? dict.calc_less_storage : dict.calc_more_storage;
                document.getElementById(profile.saving).textContent = `${Math.abs(Math.round(difference))}% ${label}`;
            }
        });
    }

    window.updateCalculatorLabels = recalculate;

    camSlider.addEventListener('input', recalculate);
    daysSlider.addEventListener('input', recalculate);
    profiles.forEach(profile => document.getElementById(profile.input).addEventListener('input', recalculate));
    diskInput.addEventListener('input', recalculate);
    diskCountInput.addEventListener('input', recalculate);

    recalculate();
}

/* ==========================================================================
   5. İletişim & Teklif Formu Yönetimi (Çok Dilli Başarı Bildirimi)
   ========================================================================== */
function initContactForm() {
    const form = document.getElementById('projectQuoteForm');
    if (!form) return;

    const status = document.getElementById('formStatus');
    const subject = 'MRYTECH Web Teklif Talebi';

    form.addEventListener('submit', (e) => {
        e.preventDefault();

        const labels = currentLang === 'en'
            ? ['Name', 'Company', 'Email', 'Phone', 'Solution', 'Project notes']
            : ['Ad Soyad', 'Firma', 'E-posta', 'Telefon', 'İlgilenilen çözüm', 'Proje notu'];
        const fields = [
            document.getElementById('formName').value.trim(),
            document.getElementById('formCompany').value.trim(),
            document.getElementById('formEmail').value.trim(),
            document.getElementById('formPhone').value.trim(),
            document.getElementById('formBrand').value,
            document.getElementById('formMessage').value.trim()
        ];
        const body = fields.map((value, index) => `${labels[index]}: ${value || '-'}`).join('\n');
        const mailto = `mailto:info@mrytech.com.tr?subject=${encodeURIComponent(subject)}&body=${encodeURIComponent(body)}`;

        if (status) {
            status.textContent = currentLang === 'en'
                ? `Your email app can open a draft with the subject "${subject}". Review it and send the email to complete your request.`
                : `E-posta uygulamanızda "${subject}" konulu bir taslak açılabilir. Talebi tamamlamak için iletiyi kontrol edip göndermeniz gerekir.`;
        }

        window.location.href = mailto;
    });
}
