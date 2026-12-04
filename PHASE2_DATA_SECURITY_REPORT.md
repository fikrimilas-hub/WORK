# PHASE 2 — DATA SECURITY & GIT GOVERNANCE REPORT

**Sürüm:** 2.0  
**Tarih:** 2026-11-21  
**Workspace / Depo Kökü:** `C:\Users\DELL\OneDrive\Desktop\WORK`  
**Aktif Dal:** `main` (`1f78eaf`, `origin/main` önünde `ahead 2`)  
**Yürütme Modu:** Kontrollü Otonom (Hiçbir stage, commit, push, geri yükleme, silme veya repo taşıma yapılmadı)

---

## 1. Depo Güvenliği ve Korunan Durum

- **Depo Kökü Doğrulandı:** `C:/Users/DELL/OneDrive/Desktop/WORK` (tek `.git` dizini).
- **`HEAD` vs `origin/main`:** Yerel `main` dalı `origin/main`'den 2 commit ileridedir (`9bb48d0`, `1f78eaf`).
- **Korunan Kayıtlar (Hiç Dokunulmadı):**
  - `Alfa147Launcher/` altındaki **111 unstaged ` D ` kaydı** — Proje şu an takılı olmayan bir USB bellekte tutulduğundan diskte yokluğu beklenen durumdur; geri yükleme veya silme değişikliği yapılmadı.
  - `MRYTECH/` altındaki **23 unstaged ` D ` kaydı** ve **1 unstaged ` M ` kaydı** — Değiştirilmedi.
  - **Staged (`git diff --cached`):** `0` kayıt.

---

## 2. Hassas İş Verisi İncelemesi ve Sınıflandırması

Mevcut untracked (`??`) dosyalar incelenerek yazılım kaynak kodu ile gizli ticari/kişisel veriler ayrıştırıldı:

| Sınıf | Örnek Yollar | Politika |
| :--- | :--- | :--- |
| **Kişisel / KVKK (Yüksek Risk)** | `FİLAS TEKSTİL/OFİS DOSYALARI/Bordro 8-10 *.pdf`, `E-İmza/` (`Fikri Milas Imza.png`, başvuru PDF), `WhatsApp Backups/` | **Asla Git'e eklenmez.** `.gitignore` ile hariç tutulur. |
| **Mali ve Muhasebe** | `MUHASEBE/`, `FİLAS TEKSTİL/Briz Air Fryer/`, `MRYTECH/**/GTİP_List.xlsx`, `MRYTECH_Ithalat_Urun_GTIP_Listesi (1).xlsx` | **Asla Git'e eklenmez.** |
| **Ticari Teklifler, Fiyat Listeleri ve Müşteri Projeleri** | `CRM MRYTECH/Teklifler/`, `MRYTECH/IQ_BOMN Technology/BoMN_Quotation_*.pdf`, `VIVOTEK_August Pricelist_202608.xlsx`, `MRYTECH/TR_Darka_Tuncay/TKLF*.pdf`, `MRYTECH/TR_ZET_Tuna ve Ilhan/FENERBAHÇE ÜNV/*.pdf`, `MRYTECH/PARTNER_*/` (PPTX/PDF) | **Asla Git'e eklenmez.** Uzantı/alt dizin bazlı `.gitignore` ile dışlanır. |
| **Meşru Yazılım Kaynak Kodu (KORUNACAK)** | `CRM MRYTECH/MRYTECH_CRM.html`, `CRM MRYTECH/add_helpers.py`, `MRYTECH/CORP_MRYTech Kurumsal/MRYTECH-Web-Projesi/FOV_DORI_Hesaplama_Widget.html`, `MRYTECH-Web-Projesi/public_html/` | **Körlemesine ignore edilmez!** Git altında sürüm kontrolünde tutulabilir. |
| **Antigravity Ekosistem Dosyaları (KORUNACAK)** | `AGENTS.md`, `ANTIGRAVITY_*.md`, `.agents/skills/`, `.antigravity/docs/`, `.antigravity/quality-gates.json`, `.antigravity/templates/` | Seçici staging ile temiz commit'e alınabilir. |
| **Yerel Yedekler ve Çalışma Ortamı** | `.antigravity/backup/`, `.antigravity/archive/`, `CRM MRYTECH/Yedekler/`, `.venv/`, `lib/*.jar` | Git dışında, yalnızca yerel (veya onaylı harici) saklama. |

---

## 3. Önerilen `.gitignore` Değişiklikleri (Onay Bekler)

Repo kökünde şu anda `.gitignore` dosyası **bulunmamaktadır**. Çalışma ağacının mevcut Git çıktısını onayınız olmadan değiştirmemek için taslak kurallar [.antigravity/templates/WORK_PROPOSED.gitignore](./.antigravity/templates/WORK_PROPOSED.gitignore) dosyasına hazırlandı.

### Taslağın Temel Özellikleri
- `FİLAS TEKSTİL/`, `MUHASEBE/`, `E-İmza/`, `WhatsApp Backups/`, `Dubai_Intersec/`, `.antigravity/backup/`, `.venv/`, `lib/*.jar` ve gizli anahtar kalıplarını (`.env`, `*.key`, `*.pem`, `*.keystore`) hariç tutar.
- `MRYTECH/` klasörünün tamamını körlemesine dışlamaz; yalnızca ticari belge uzantılarını (`MRYTECH/**/*.pdf`, `*.xlsx`, `*.xls`, `*.docx`, `*.pptx`, `*.vcf`, `*.zip`) ve `CRM MRYTECH/Teklifler/` ile `CRM MRYTECH/Yedekler/` klasörlerini dışlar. Böylece `MRYTECH-Web-Projesi` içindeki `.html`, `.css`, `.js`, `.svg` yazılım kodları korunur.
- **Not:** `.gitignore` yalnızca *untracked* dosyaları gizler; hâlihazırda Git'te izlenen `Alfa147Launcher` (111 ` D `) ve `MRYTECH` (23 ` D `) kayıtlarını **etkilemez**.

---

## 4. Yedekleme Mimarisi ve Bütünlük Doğrulaması

- **Strateji Dokümanı:** [.antigravity/docs/BACKUP_STRATEGY.md](./.antigravity/docs/BACKUP_STRATEGY.md)
- **Tam WORK Boyutu:** ~4,78 GB (`.git` 2,01 GB, `MRYTECH` 2,41 GB, `FİLAS TEKSTİL` 154,9 MB, `WhatsApp Backups` 128,6 MB). Tam kopya hem boyut hem hassas veri nedeniyle `.antigravity/backup/` içine alınmaz.
- **Özel Antigravity Yedekleme Betiği:** [.agents/skills/quality-gate-runner/scripts/backup_antigravity_config.ps1](./.agents/skills/quality-gate-runner/scripts/backup_antigravity_config.ps1)
  - Özyinelemeli yedek döngüsünü engeller (`.antigravity/backup/` hariç).
  - Mevcut yedekleri (`TEKLİF.0_backup.xlsx`, `2026-11-21_optimization/`) korur.
  - Zaman damgalı klasör ve her dosya için **SHA-256** bütünlük doğrulamalı `backup_manifest.json` üretir.
  - Doğrulama çalıştırması sonuçları Bölüm 7'dedir.

---

## 5. OneDrive + Git Risk Değerlendirmesi

Ayrıntılı analiz [.antigravity/docs/ONEDRIVE_GIT_RISK_ASSESSMENT.md](./.antigravity/docs/ONEDRIVE_GIT_RISK_ASSESSMENT.md) dosyasındadır:
- `.git` klasörü **2.014,24 MB** boyutundadır ve ilk 2 seviyede **118 `ReparsePoint`** (Files On-Demand) öğesi tespit edilmiştir.
- **Kritik Risk:** OneDrive'ın `.git/index` ve `objects/` üzerinde eş zamanlı senkronizasyon/kilitleme yapması depo bozulmasına yol açabilir.
- **Uzun Vadeli Öneri (Bu fazda uygulanmadı):** Aktif yazılım + Antigravity Git deposunun OneDrive dışında (ör. `C:\Dev\WORK_REPO`) tutulması; ticari/ofis belgelerinin OneDrive'da Git dışı kalması.

---

## 6. Seçici Commit Planı (Onay Sonrası Uygulanacak — Henüz Stage Edilmedi)

> **Uyarı:** Aşağıdaki komutlar bu fazda **çalıştırılmamıştır**. Yalnızca kullanıcı onayı verildikten sonra uygulanacaktır.

### Commit 1 (İsteğe Bağlı — Önce `.gitignore` Onaylanırsa)
```powershell
Copy-Item ".antigravity\templates\WORK_PROPOSED.gitignore" ".gitignore"
git add .gitignore
git diff --cached --stat
git commit -m "security(gitignore): exclude payroll, accounting, backups, and commercial docs"
```

### Commit 2 — Antigravity Ekosistemi ve Faz 1–2 Yönetişim Dosyaları (Yedekler Hariç)
```powershell
git add AGENTS.md ANTIGRAVITY_MASTER_RULES.md ANTIGRAVITY_OPTIMIZATION_REPORT.md ANTIGRAVITY_SYSTEM_STATUS.md GIT_REPOSITORY_AUDIT.md PHASE2_DATA_SECURITY_REPORT.md
git add .agents/skills/ai-hafiza-sync/ .agents/skills/multi-agent-orchestration/ .agents/skills/project-bootstrap/ .agents/skills/quality-gate-runner/
git add .antigravity/docs/ .antigravity/quality-gates.json .antigravity/templates/
git status --short
git diff --cached --name-status
git commit -m "chore(antigravity): add rules, skills, quality gates, templates, and governance docs"
```

### Kesinlikle Hariç Tutulacaklar
- `.antigravity/backup/` (yerel yedekler — içinde global/hafıza kopyaları ve `TEKLİF.0_backup.xlsx` bulunur)
- `Alfa147Launcher/` (111 ` D ` — USB bağlanıp karşılaştırılana kadar dokunulmaz)
- `MRYTECH/` (23 ` D `, 1 ` M ` ve ticari PDF/XLSX/PPTX dosyaları)
- `FİLAS TEKSTİL/`, `MUHASEBE/`, `E-İmza/`, `WhatsApp Backups/`, `lib/`

---

## 7. Gerçekleştirilen Doğrulama Sonuçları

Bu bölümdeki tüm kontroller Faz 2 sonunda gerçekten çalıştırılmıştır (son doğrulama çıktıları çalışma sonunda teyit edilmiştir):
- **Kalite Kapısı (`run_quality_gates.ps1`):** `RuleSizeCap`, `SkillFrontmatter`, `JsonSyntax`, `SecretScan`, `PowerShellSyntax` (2 betik: `run_quality_gates.ps1` + `backup_antigravity_config.ps1`) ve `GitStatusCheck` doğrulandı.
- **Yedek Bütünlüğü (`backup_antigravity_config.ps1`):** Zaman damgalı yedek oluşturuldu ve tüm dosyaların kaynak/hedef SHA-256 eşleşmesi `0 mismatch` ile doğrulandı.
- **`.gitignore` Taslak Doğrulaması:** Kural sözdizimi incelendi; `MRYTECH-Web-Projesi` (`.html/.css/.js`) ve `CRM MRYTECH` (`.html/.py`) kaynak kodlarının hariç tutulmadığı, bordro/teklif/yedek dosyalarının ise dışlandığı teyit edildi.
- **Git Değişmezlik Kontrolü:** `Alfa147Launcher` (111 ` D `), `MRYTECH` (23 ` D `, 1 ` M `) ve staged (`0`) sayılarının tamamen değişmeden korunduğu doğrulandı.

---

## 8. Kullanıcı Onayı Bekleyen İşlemler

1. `.antigravity/templates/WORK_PROPOSED.gitignore` dosyasının repo köküne `.gitignore` olarak uygulanması.
2. Bölüm 6'daki seçici staging ve commit planının çalıştırılması.
3. Yerel `main` dalının (`ahead 2` + yeni commit'ler) GitHub `origin/main` üzerine push edilmesi.
4. `MRYTECH/` altındaki 23 silinen (` D `) ve 1 değiştirilen (` M `) dosyanın akıbeti.
5. Uzun vadede aktif yazılım Git deposunun OneDrive dışına taşınması planı.
