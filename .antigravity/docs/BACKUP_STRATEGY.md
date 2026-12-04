# BACKUP STRATEGY & RECOVERY ARCHITECTURE

**Sürüm:** 2.0  
**Tarih:** 2026-11-21  
**Kapsam:** Antigravity yapılandırması, kurallar, beceriler, şablonlar, teknik dokümantasyon ve `AI_Hafiza` entegrasyon dosyaları.

---

## 1. Mevcut WORK Boyut ve Hassasiyet Değerlendirmesi (Tam Yedek Öncesi Analiz)

2026-11-21 tarihinde ölçülen gerçek dizin boyutları:

| Klasör | Boyut (MB) | Sınıf | Yedekleme Stratejisi |
| :--- | :---: | :--- | :--- |
| `.agents` + `.antigravity` (yedekler hariç) | **~0,22 MB** | Antigravity Altyapısı | Otomatik, zaman damgalı, SHA-256 doğrulamalı yerel yedek |
| `CRM MRYTECH` | 26,64 MB | Yazılım + Ticari Teklif/Yedek | Kaynak kod Git'te; `Yedekler/` ve `Teklifler/` ayrı iş yedeğinde |
| `MRYTECH` | **2.408,54 MB** | Ticari Proje + Web Kaynak Kodu | Tam kopya `.antigravity/backup/` içine **ALINMAZ** (çok büyük + OneDrive ReparsePoint) |
| `.git` | **2.014,24 MB** | Git Depo Geçmişi | Doğrudan kopyalanmaz; `git bundle` veya uzak repo/harici disk ile yedeklenir |
| `FİLAS TEKSTİL` | 154,89 MB | Hassas İş / Bordro (KVKK) | Git ve Antigravity config yedeği dışında tutulur; şifreli harici disk / bulut yedeği |
| `WhatsApp Backups` | 128,58 MB | Kişisel / Ticari Sohbetler | Git ve Antigravity config yedeği dışında tutulur |
| `.venv` | 29,38 MB | Yeniden Üretilebilir Python Ortamı | Yedeklenmez (`requirements.txt` yeterlidir) |
| `MUHASEBE` / `E-İmza` / `Dubai_Intersec` | 13,04 MB | Hassas Mali / Kimlik Belgeleri | Git dışı, ayrı kurumsal yedek |
| `lib` | 2,86 MB | Harici JAR Kütüphanesi | Yedeklenmez (bağımlılık olarak yeniden indirilebilir) |

> **Sonuç:** `WORK` klasörünün tamamı ~4,78 GB olup yüksek oranda hassas ticari/kişisel belge (bordro, e-imza, muhasebe, teklifler) içermektedir. Bu nedenle tam `WORK` yedeği **asla** `.antigravity/backup/` içine alınmamalı ve GitHub'a yüklenmemelidir.

---

## 2. Özel Antigravity Yapılandırma Yedekleme Mimarisi

Antigravity ekosisteminin tamamı `< 1 MB` boyutundadır ve hızlı, deterministik, özyinelemesiz şekilde yedeklenir.

### Yedeklenen Kapsam
1. **Global Kurallar:** `C:\Users\DELL\.gemini\GEMINI.md`
2. **Workspace Kuralları ve Raporlar:** `AGENTS.md`, `ANTIGRAVITY_MASTER_RULES.md`, `ANTIGRAVITY_SYSTEM_STATUS.md`, `ANTIGRAVITY_OPTIMIZATION_REPORT.md`
3. **Agent Skills:** `.agents/skills/` (tüm beceri klasörleri ve betikler)
4. **Antigravity Yapılandırmaları:** `.antigravity/quality-gates.json`, `.antigravity/knowledge.md`, `.antigravity/docs/`, `.antigravity/templates/`
5. **AI Hafıza İndeks ve Oturum Dosyaları:** `C:\Users\DELL\Drive'ım\AI_Hafiza\00_MASTER_INDEX.md` ve `sessions/` (büyük/hassas iş dosyaları hariç)

### Kesin Dışlamalar (Anti-Loop ve Güvenlik)
- `.antigravity/backup/` (özyinelemeli yedek döngüsünü önlemek için kesinlikle hariç)
- `.git/`, `.venv/`, `node_modules/`, `build/`, `dist/`, `__pycache__/`, `*.apk`, `*.class`, `*.jar`
- `FİLAS TEKSTİL/`, `MUHASEBE/`, `E-İmza/`, `WhatsApp Backups/`, `MRYTECH/` ticari belgeleri
- `.env`, `*.key`, `*.pem`, `*.keystore`

---

## 3. Çalıştırma ve Bütünlük Doğrulama

**Yedekleme Betiği:** `.agents/skills/quality-gate-runner/scripts/backup_antigravity_config.ps1`

```powershell
powershell -ExecutionPolicy Bypass -File ".agents/skills/quality-gate-runner/scripts/backup_antigravity_config.ps1"
```

### Betiğin Garantileri
- **Zaman Damgalı Klasör:** `.antigravity/backup/config_YYYY-MM-DD_HHmmss/` altında yeni klasör açar; mevcut yedekleri **asla silmez veya üzerine yazmaz**.
- **Özyineleme Koruması:** `.antigravity/backup/` dizinini kopyalama kaynağından hariç tutar.
- **SHA-256 Bütünlük Manifestosu:** Yedeklenen her dosyanın göreli yolu, boyutu ve SHA-256 özeti `backup_manifest.json` içine yazılır ve kopyalama sonrası kaynak-hedef SHA-256 eşleşmesi doğrulanır.

---

## 4. Geri Yükleme (Restoration) Prosedürü

1. İlgili zaman damgalı yedek klasörünü seç: `.antigravity/backup/config_<TIMESTAMP>/`
2. Önce `backup_manifest.json` içindeki SHA-256 değerlerini mevcut yedek dosyalarıyla doğrula.
3. Geri yüklemeden önce mevcut bozuk/eski dosyaların anlık bir kopyasını ayrı bir `.pre_restore` klasörüne al.
4. Yalnızca geri yüklenmesi gereken dosyaları hedef yollarına kopyala.
5. Geri yükleme sonrası kalite kapısını çalıştır:
   ```powershell
   powershell -ExecutionPolicy Bypass -File ".agents/skills/quality-gate-runner/scripts/run_quality_gates.ps1"
   ```

---

## 5. Harici Yükleme ve Saklama Politikası

- Hiçbir yedek klasörü (`.antigravity/backup/`) GitHub'a veya harici bulut servislerine **kullanıcı onayı olmadan** yüklenmez.
- Mevcut yedekler (`TEKLİF.0_backup.xlsx`, `2026-11-21_optimization/`) korunur; temizlik yalnızca kullanıcı onayıyla yapılır.
