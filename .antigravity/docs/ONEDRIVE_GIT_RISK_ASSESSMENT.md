# ONEDRIVE + GIT RISK ASSESSMENT

**Sürüm:** 2.0  
**Tarih:** 2026-11-21  
**İncelenen Yol:** `C:\Users\DELL\OneDrive\Desktop\WORK`

---

## 1. Tespit Edilen Mevcut Durum

2026-11-21 tarihinde yapılan salt okunur dosya sistemi denetiminde:
- Git deposu doğrudan OneDrive tarafından senkronize edilen `C:\Users\DELL\OneDrive\Desktop\WORK` dizinindedir.
- `.git` dizini **2.014,24 MB (~2,01 GB)** boyutundadır.
- İlk 2 dizin seviyesinde taranan 788 öğeden **118 tanesi `ReparsePoint`** (OneDrive Files On-Demand) özniteliğine sahiptir (`MRYTECH`, `FİLAS TEKSTİL`, `WhatsApp Backups` dahil).
- Çalışma ağacında `Alfa147Launcher/` (111 dosya — USB bellekte olduğu biliniyor) ve `MRYTECH/` (23 dosya) altında toplam 134 unstaged silme (` D `) kaydı bulunmaktadır.

---

## 2. Teknik Risk Analizi

| Risk Kategorisi | Etki Düzeyi | Mekanizma ve Somut Tehlike |
| :--- | :---: | :--- |
| **1. Git Metadata Senkronizasyonu (`.git/index`, `objects/`, `refs/`)** | **KRİTİK** | Git, her komutta `.git/` içindeki yüzlerce küçük dosyayı atomik olarak günceller. OneDrive bu dosyaları arka planda senkronize ederken çakışma kopyaları (`HEAD-DESKTOP-XXXX`, `index-conflict`) oluşturabilir; bu durum **depo bozulmasına (corrupt index / broken refs)** yol açar. |
| **2. Dosya Kilitleme (File Locking)** | **YÜKSEK** | OneDrive istemcisi bir dosyayı tararken/yüklerken kilitlerse `git status`, `git add`, `git commit` veya `git gc` işlemleri `Unable to create '.git/index.lock'` veya `Permission denied` hatalarıyla yarım kalabilir. |
| **3. Files On-Demand & Online-Only Dosyalar** | **YÜKSEK** | `ReparsePoint` olarak işaretlenen dosyalar buluttan geri çağrılırken (hydration) gecikme, zaman aşımı veya erişim hatası oluşabilir; çevrimdışı modda Git bu dosyaları eksik/değişmiş görebilir. |
| **4. Senkronizasyon Çakışmaları** | **ORTA-YÜKSEK** | Birden fazla cihazda OneDrive açıksa, eş zamanlı dosya değişiklikleri Git'ten bağımsız olarak üzerine yazılabilir veya mükerrer dosya üretilebilir. |
| **5. Performans ve Depolama Şişmesi** | **ORTA** | 2,01 GB boyutundaki `.git` klasörünün her pack/object değişiminde OneDrive tarafından yeniden taranması CPU, disk G/Ç ve ağ kotasını tüketir. |

---

## 3. Uzun Vadeli Önerilen Mimari

> **Önemli:** Bu fazda depo **TAŞINMAMIŞTIR**. Aşağıdaki mimari, kullanıcı onayıyla ileride uygulanmak üzere önerilen en güvenli hedef yapıdır.

### Önerilen Ayrıştırma Modeli
1. **Aktif Yazılım ve Antigravity Git Deposu (OneDrive DIŞINDA):**
   - Önerilen yerel yol: `C:\Dev\WORK_REPO` (veya `C:\Projects\MRYTECH_DEV`)
   - İçeriği: Yalnızca yazılım kaynak kodları (`CRM MRYTECH` kodu, `MRYTECH-Web-Projesi` kodu, `AGENTS.md`, `.agents/`, `.antigravity/docs/`, `.antigravity/templates/`, kalite kapıları).
   - Avantaj: Sıfır OneDrive kilidi, sıfır `.git` bozulma riski, çok daha küçük depo boyutu (`< 50 MB`).
2. **Ticari, Mali ve Ofis Belgeleri (OneDrive İÇİNDE, Git DIŞINDA):**
   - Mevcut yol: `C:\Users\DELL\OneDrive\Desktop\WORK` (veya `OneDrive\MRYTECH_Docs`, `FİLAS TEKSTİL`, `MUHASEBE`, `E-İmza`).
   - Avantaj: Ofis dosyaları (Excel, PDF, PPTX, bordro) OneDrive sürüm geçmişi ve çoklu cihaz erişimiyle korunur; Git geçmişini şişirmez ve yanlışlıkla GitHub'a sızmaz.
3. **Ortak AI Hafıza (`AI_Hafiza`):**
   - Mevcut yol: `C:\Users\DELL\Drive'ım\AI_Hafiza` (Google Drive).
   - Git deposu değildir; yalnızca salt metin/Markdown oturum notları tutulduğu için bulut senkronizasyonuyla uyumludur.

---

## 4. Kısa Vadeli (Taşıma Öncesi) Risk Azaltma Önlemleri

Depo OneDrive içinde kaldığı sürece:
1. `.git` klasörünü OneDrive ayarlarında **"Bu cihazda her zaman sakla" (Always keep on this device)** olarak tut.
2. Yoğun Git işlemleri (`commit`, `gc`, `merge`) sırasında OneDrive senkronizasyonunun aktif çakışma üretmediğini kontrol et.
3. Hassas ve büyük iş klasörlerini `.gitignore` ile Git takibinden hariç tut (onay sonrası).
4. Kritik işlemlerden önce `backup_antigravity_config.ps1` ile yerel yedek al.
