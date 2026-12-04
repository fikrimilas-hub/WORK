# AI_Hafiza Güncelleme Notu — Git Güvenliği ve `WORK\AI` Merkezi Kurulumu

**Tarih:** 2026-11-21  
**Hedef Hafıza Klasörü:** `C:\Users\DELL\Drive'ım\AI_Hafiza\sessions\` (Onay sonrası eklenmeye hazır not)  
**Workspace:** `C:\Users\DELL\OneDrive\Desktop\WORK`

---

## 1. Alınan Kritik Mimari Kararlar

1. **Merkezi `WORK\AI` Yapısı Kuruldu (İşaretçi Tabanlı, Kopyasız):**
   - `WORK\AI\00_CORE .. 09_REPORTS` klasör yapısı oluşturuldu.
   - Antigravity'nin zorunlu otomatik keşif konumları (`AGENTS.md`, `.agents/skills/`, global `C:\Users\DELL\.gemini\GEMINI.md` ve `config\`) yerinde bırakıldı.
   - Gemini Desktop, Claude ve Codex yapılandırmalarına dokunulmadı.
   - `C:\Users\DELL\Drive'ım\AI_Hafiza` tek ve kanonik ortak hafıza kaynağı olarak korundu; `WORK\AI\01_SHARED_MEMORY\` içine kopyalanmadı.
   - **Symlink / Junction Kullanılmadı:** `git config core.symlinks = false`, Windows Developer Mode kapalı ve OneDrive ↔ Google Drive çift bulut senkronizasyon çakışması riski nedeniyle yalnızca işaretçi (`MEMORY_POINTER.md`) mimarisi benimsendi.

2. **Git Güvenliği ve Seçici Commit'ler (Yerel — Push Beklemede):**
   - Repo köküne `.gitignore` eklendi (**Commit 1:** `05025c4`) — KVKK bordroları (`FİLAS TEKSTİL/`), `MUHASEBE/`, `E-İmza/`, `WhatsApp Backups/`, `.antigravity/backup/`, `AI/08_BACKUPS/*`, `MRYTECH` ticari belgeleri ve eski WordPress yedekleri (`**/wp-config.php`, `**/error_log`, `MRYTECH/**/public_html/OLD/`) dışlandı; `MRYTECH-Web-Projesi` ve `CRM MRYTECH` yazılım kodları korundu.
   - Onaylı 27 Antigravity kural/beceri/şablon/rapor dosyası seçici olarak commit edildi (**Commit 2:** `239d9ab`).
   - GitHub'a push (`origin/main`) kullanıcı onayı gelene kadar bekletiliyor (`main` yerel olarak `ahead 4`).

3. **Korunan Harici ve Ticari Kayıtlar:**
   - `Alfa147Launcher/` altındaki 111 ` D ` kaydına dokunulmadı (proje şu an takılı olmayan USB bellekte).
   - `MRYTECH/` altındaki 23 ` D ` kaydının 18'inin bilinçli klasör taşıması olduğu (`website/` → `public_html/`, `Samrai City` → `PROJECTS/`, `AZRA`), 3'ünün eski `.bak` dosyası olduğu doğrulandı; bulunamayan 2 dosya ve 1 güncel Excel teklifine (`Fenerbahce Unv_Genetec_Teklifi.xlsx`) dokunulmadı.

---

## 2. Sonraki Oturumlar İçin Açık Görevler
- `WORK\AI\` ve `AI_CENTRALIZATION_AUDIT.md` dosyalarının seçici olarak Commit 3'e alınması (kullanıcı onayıyla).
- Bu notun `C:\Users\DELL\Drive'ım\AI_Hafiza\sessions\` altına eklenmesi ve `00_MASTER_INDEX.md` güncellemesi (kullanıcı onayıyla).
- Yerel `main` dalının GitHub `origin/main` üzerine push edilmesi (ayrı açık onay gerektirir).
- Uzun vadede aktif yazılım + `WORK\AI` Git deposunun OneDrive dışına taşınması değerlendirmesi.
