# AI CENTRALIZATION AUDIT (`WORK\AI`)

**Tarih:** 2026-11-21  
**Workspace:** `C:\Users\DELL\OneDrive\Desktop\WORK`  
**Kanonik Ortak Hafıza (`AI_Hafiza`):** `C:\Users\DELL\Drive'ım\AI_Hafiza`  
**Denetim Türü:** Salt Okunur Mimari İnceleme (Bu rapor dışında hiçbir dosya/klasör oluşturulmadı, taşınmadı veya değiştirilmedi.)

---

## 1. Tespit Edilen AI Araçları ve Yapılandırma Konumları

Makinede ve `WORK` çalışma alanında yapılan salt okunur taramada aşağıdaki AI araçları ve yapılandırma kökleri tespit edildi:

| AI Aracı / Sistem | Tespit Edilen Konum | Tür | Otomatik Yükleme / Keşif Mekanizması |
| :--- | :--- | :--- | :--- |
| **Antigravity (Global Kurallar)** | `C:\Users\DELL\.gemini\GEMINI.md` | Global Kural | Tüm projelerde her oturumda otomatik yüklenir (24 KB limit). |
| **Antigravity (Global Config/Plugins/Skills)** | `C:\Users\DELL\.gemini\config\` | Global Yapılandırma | `config.json`, `mcp_config.json`, 4 plugin, 30 GCP/Data skill otomatik keşfedilir. |
| **Antigravity (Core & IDE)** | `C:\Users\DELL\.gemini\antigravity\`, `C:\Users\DELL\.antigravity-ide\` | Uygulama / IDE | Yerleşik beceriler ve IDE uzantı verileri (manuel taşınmaz). |
| **Antigravity (Workspace Kuralı)** | `WORK\AGENTS.md` | Workspace Kuralı | `WORK` kökünden yukarı/aşağı otomatik keşfedilir ve her oturumda yüklenir. |
| **Antigravity (Workspace Skills/Workflows)** | `WORK\.agents\skills\*\SKILL.md`, `WORK\.agents\workflows\` | Workspace Beceri | 18 skill yalnızca `.agents/` (veya `.agent/`, `_agents/`, `_agent/`) altından otomatik keşfedilir. |
| **Antigravity (Workspace Yardımcı Dizin)** | `WORK\.antigravity\` | Proje Yönetişimi | `docs/`, `templates/`, `quality-gates.json`, `knowledge.md`, `backup/`, `archive/`. |
| **Gemini Desktop** | `C:\Users\DELL\AppData\Roaming\Gemini` | Masaüstü Uygulama | Uygulama verisi; ortak hafızayı `@Google Drive` üzerinden `AI_Hafiza` klasöründen okur. |
| **Claude (Anthropic)** | `C:\Users\DELL\.claude` | CLI / Yerel Ayar | Google Drive bağlayıcısıyla `AI_Hafiza\Claude_Notlari.txt` ve ortak dosyaları okur/yazar. |
| **Codex** | `C:\Users\DELL\.codex` | Global CLI Ayarı | Makine düzeyinde mevcut (eski workspace `.codex` 2 Kasım 2026'da temizlenmiş). |
| **VS Code / IDE Ayarları** | `WORK\.vscode\settings.json` | Workspace IDE | Workspace özelinde IDE ayarları. |
| **Ortak Hafıza (Kanonik Kaynak)** | `C:\Users\DELL\Drive'ım\AI_Hafiza` | Google Drive (NTFS) | Antigravity, Gemini Desktop, Claude ve NotebookLM tarafından paylaşılan tek gerçek kaynak. |

---

## 2. Otomatik Yükleme Kuralları ve Çakışma Analizi

### Çakışma Kontrolü
- `C:\Users\DELL\OneDrive\Desktop\WORK\AI` şu anda **mevcut değildir** (`Test-Path = False`). İsim veya dizin çakışması yoktur.

### Kritik Teknik Kısıt: Antigravity Keşif Yolları Sabittir
Antigravity'nin özelleştirme keşif sistemi (`agy-customizations`) yalnızca şu konumları otomatik tarar:
1. Workspace kökü ve üst dizinler: `AGENTS.md`, `GEMINI.md`, `.agents/skills/*/SKILL.md`, `.agents/rules/*.md`, `.agents/skills.json`
2. Global dizin: `~/.gemini/GEMINI.md` ve `~/.gemini/config/`

> **Sonuç:** `AGENTS.md`, `.agents/skills/` veya global `GEMINI.md` dosyalarını `WORK\AI\` içine **taşırsanız Antigravity bunları otomatik yükleyemez!** Bu nedenle bu dosyalar kendi zorunlu konumlarında kalmalı; `WORK\AI\` bu yapıların **insan-dostu, çoklu-AI uyumlu merkezi dizin ve dokümantasyon/prompt/proje yönetim katmanı** olarak konumlandırılmalıdır.

---

## 3. Dosya Konumlandırma Matrisi: Ne Yerinde Kalmalı, Ne `WORK\AI` İçinde Yönetilmeli?

### A. Kendi Yerinde Kalması Zorunlu Olanlar (TAŞINMAZ)
| Mevcut Konum | Neden Yerinde Kalmalı? |
| :--- | :--- |
| `C:\Users\DELL\Drive'ım\AI_Hafiza` | Google Drive üzerinden Claude, Gemini Desktop ve NotebookLM'in bağlandığı tek kanonik kaynak. Taşınmaz, çoğaltılmaz. |
| `C:\Users\DELL\.gemini\GEMINI.md` & `config\` | Antigravity'nin makine geneli zorunlu global yolu. |
| `WORK\AGENTS.md` | Antigravity'nin workspace kökünde otomatik okuduğu zorunlu kural dosyası. |
| `WORK\.agents\skills\` & `.agents\workflows\` | Antigravity'nin skill/workflow otomatik keşif yolu. |
| `WORK\.antigravity\backup\` & `archive\` | Mevcut yedekler (`TEKLİF.0_backup.xlsx`, `2026-11-21_optimization`, `config_2026-11-21_023920`) korunur. |
| `WORK\MRYTECH\`, `FİLAS TEKSTİL\`, `MUHASEBE\`, `E-İmza\`, `WhatsApp Backups\` | Şirket ve kişisel veriler; `WORK\AI\` içine **asla** kopyalanmaz. |

### B. `WORK\AI\` Altında Yönetilecek Hedef Yapı (Çakışmasız ve Genişletilebilir)

| Hedef Klasör | Rolü ve İçeriği | Mevcut Sistemle İlişkisi |
| :--- | :--- | :--- |
| `AI/00_CORE` | Merkezi sistem özeti (`README.md`), yönetişim indeksleri, `ANTIGRAVITY_MASTER_RULES.md` ve `AGENTS.md` için işaretçi/rehber | `AGENTS.md` ve `GEMINI.md` yerinde kalır; `00_CORE` tüm AI araçları için üst harita olur. |
| `AI/01_SHARED_MEMORY` | `AI_Hafiza` bağlantı rehberi (`MEMORY_POINTER.md`), oturum şablonu ve protokol özeti | **Kopya/symlink YOK.** `C:\Users\DELL\Drive'ım\AI_Hafiza` tek kaynak olarak referanslanır. |
| `AI/02_AGENTS_SKILLS` | Beceri kataloğu (`SKILLS_CATALOG.md`), çoklu ajan rol rehberi ve yeni beceri tasarım şablonu | Çalışan `SKILL.md` dosyaları `.agents/skills/` altında kalır; burada kataloglanır. |
| `AI/03_PROMPTS` | Yeniden kullanılabilir sistem/analiz/denetim prompt kütüphanesi (Antigravity, Claude, Gemini ortak) | Yeni alan — mevcut yapıyla sıfır çakışma. |
| `AI/04_PROJECTS` | Aktif projelerin AI bağlam özetleri (`MRYTECH`, `CRM MRYTECH`, `Nuvola Tex`, `Virtual Influencer` — yalnızca ticari sır içermeyen teknik özetler) | Hassas teklif/bordro/mali veri içermez; yalnızca mimari ve görev bağlamı tutar. |
| `AI/05_TOOLS_CONFIG` | Antigravity, Gemini, Claude, Codex, MCP ve kalite kapısı yapılandırma haritası (`TOOLS_INVENTORY.md` — **sıfır secret/token**) | Gerçek config dosyaları kendi yollarında kalır; burada belge ve şablonları tutulur. |
| `AI/06_WORKFLOWS` | Çoklu ajan akışları, faz yürütme şablonları, kalite kapısı ve yedekleme çalıştırma rehberleri | `.antigravity/docs/MULTI_AGENT_WORKFLOW.md` ve `GIT_GOVERNANCE.md` ile uyumlu indekslenir. |
| `AI/07_DOCUMENTATION` | Mimari rehberler, standartlar, proje başlangıç kılavuzu (`.antigravity/templates/project-starter/` referansı) | Teknik dokümantasyon merkezi. |
| `AI/08_BACKUPS` | Yalnızca yedekleme prosedürü ve manifest indeksi (`BACKUP_INDEX.md`) — **ham yedek arşivi Git'e girmez** | Mevcut `.antigravity/backup/` korunur; ileride istenirse yerel yedek hedefi buraya yönlendirilebilir (`.gitignore` altında). |
| `AI/09_REPORTS` | Denetim, optimizasyon ve sistem durumu raporlarının arşivi/indeksi (`REPORTS_INDEX.md`) | Mevcut kök raporlar (`ANTIGRAVITY_*.md`, `GIT_*.md`, `PHASE2_*.md`) şimdilik yerinde kalır; yeni raporlar veya indeks burada toplanır. |

---

## 4. Symlink / Junction ve OneDrive Uyumluluk Araştırması

Ortamda yapılan gerçek teknik ölçümler:

| Kontrol | Ölçülen Gerçek Değer | Etki |
| :--- | :--- | :--- |
| `git config core.symlinks` | **`false`** | Git for Windows symlink'leri takip etmez; symlink'i metin dosyasına çevirip kırar. |
| Windows Developer Mode | **Etkin değil** (kayıt değeri yok) | Yönetici yetkisi (UAC) olmadan NTFS symlink (`mklink`) oluşturulamaz. |
| `C:\Users\DELL\Drive'ım` | Normal NTFS klasörü (`LinkType` yok) | Google Drive istemcisi tarafından senkronize edilir. |
| `WORK` (`OneDrive`) | `ReparsePoint` (118 öğe, Files On-Demand) | OneDrive istemcisi tarafından senkronize edilir. |

### Kritik Karar: Symlink ve Junction ÖNERİLMEZ
1. **Çift Bulut Çakışması (OneDrive ↔ Google Drive):** `WORK\AI\01_SHARED_MEMORY` altından `C:\Users\DELL\Drive'ım\AI_Hafiza` klasörüne NTFS Junction (`mklink /J`) bağlamak, OneDrive'ın Google Drive klasörünü de kendi bulutuna senkronize etmeye çalışmasına, dosya kilitlemelerine, mükerrer kopyalara ve senkronizasyon döngülerine yol açabilir.
2. **Git Kırılması:** `core.symlinks = false` nedeniyle `.agents/skills` veya `AGENTS.md` için symlink kullanımı Git altında tutarsız davranır.
3. **Doğru Mimari (Pointer + Single Source of Truth):**
   - `AI_Hafiza` yalnızca Google Drive'da yaşar; `AI/01_SHARED_MEMORY/MEMORY_POINTER.md` içinden tam yolu ve okuma/yazma protokolüyle referanslanır.
   - İleride `AI_Hafiza` ile `WORK\AI` arasında tek yönlü salt okunur durum kontrolü (ör. son oturum tarihini doğrulayan bir PowerShell betiği) gerekirse kopyalama/junction olmadan doğrudan yol üzerinden okuma yapılır.

---

## 5. Git İzleme (Tracking) ve `.gitignore` Önerisi (`WORK\AI` için)

| Yol | Git Durumu | Gerekçe |
| :--- | :---: | :--- |
| `AI/00_CORE/` .. `AI/07_DOCUMENTATION/` | **Git'te İzlenmeli (Tracked)** | Saf Markdown/JSON şablon, prompt, katalog ve teknik rehberlerdir; sıfır gizli veri içerir. |
| `AI/09_REPORTS/` | **Git'te İzlenmeli (Tracked)** | Gizli anahtar ve ticari veri içermeyen teknik denetim raporlarıdır. |
| `AI/08_BACKUPS/*` (`!AI/08_BACKUPS/README.md` hariç) | **`.gitignore` ile Hariç Tutulmalı** | Yerel yedek arşivleri (özellikle global config veya `AI_Hafiza` kopyaları) Git'e girmemelidir. |
| `AI/**/.env*`, `AI/**/*secret*`, `AI/**/*token*` | **`.gitignore` ile Hariç Tutulmalı** | Yanlışlıkla kimlik bilgisi sızıntısını önlemek için. |

---

## 6. OneDrive Senkronizasyon Riskleri ve Azaltma Planı

- `WORK\AI\` yalnızca küçük, salt metin Markdown/JSON dosyalarından oluşacağı için OneDrive açısından düşük boyutlu (`< 1 MB`) ve güvenlidir.
- **Dikkat Edilmesi Gerekenler:**
  1. `AI/08_BACKUPS/` içine büyük arşiv veya `.git` kopyası koyma.
  2. `AI/` içinde symlink veya junction kullanma.
  3. Uzun vadede (bkz. `ONEDRIVE_GIT_RISK_ASSESSMENT.md`) aktif yazılım + `AI/` Git deposunun OneDrive dışında tutulması hâlâ en sağlıklı mimaridir; ancak mevcut `WORK` içinde salt metin `AI/` kurulumu mevcut Git/OneDrive riskini artırmaz.

---

## 7. Kurulum Öncesi Adım Adım Uygulama Planı (Onay Bekler)

Onayınız verildiğinde şu güvenli, sıfır-yıkımlı plan uygulanacaktır:

1. **Faz A — İskelet Oluşturma:** `WORK\AI\` altında 10 standart klasörü (`00_CORE` .. `09_REPORTS`) oluştur.
2. **Faz B — İşaretçi ve Katalog Dosyaları (Kopyalama/Taşıma Yok):**
   - `AI/00_CORE/README.md` (merkezi giriş haritası)
   - `AI/01_SHARED_MEMORY/MEMORY_POINTER.md` (`C:\Users\DELL\Drive'ım\AI_Hafiza` tek kaynak protokolü + oturum şablonu)
   - `AI/02_AGENTS_SKILLS/SKILLS_CATALOG.md` (18 workspace becerisi + 4 eklenti envanteri)
   - `AI/03_PROMPTS/README.md` (standart prompt kütüphanesi yapısı)
   - `AI/04_PROJECTS/README.md` (aktif projeler bağlam dizini — ticari sır olmadan)
   - `AI/05_TOOLS_CONFIG/TOOLS_INVENTORY.md` (Antigravity, Gemini, Claude, Codex, MCP haritası — sıfır secret)
   - `AI/06_WORKFLOWS/README.md` (çoklu ajan ve kalite kapısı akış rehberi)
   - `AI/07_DOCUMENTATION/README.md` (dokümantasyon ve `project-starter` şablon indeksi)
   - `AI/08_BACKUPS/README.md` (yedekleme politikası ve `.antigravity/backup/` referansı)
   - `AI/09_REPORTS/REPORTS_INDEX.md` (tüm Faz 1, Faz 2 ve Git denetim raporlarının indeksi)
3. **Faz C — `.gitignore` Taslağı Güncellemesi:** Onayınızla `WORK_PROPOSED.gitignore` içine `AI/08_BACKUPS/*` (`!AI/08_BACKUPS/README.md`) kuralı eklenir.
4. **Faz D — Doğrulama:** `run_quality_gates.ps1` ile gizli anahtar taraması, kural boyutu ve Git değişmezlik doğrulaması (`Alfa147Launcher` 111 ` D `, `MRYTECH` 23 ` D ` + 1 ` M `, staged `0`) çalıştırılır.
5. **Faz E — `AI_Hafiza` Oturum Güncellemesi:** Kurulum tamamlandığında `AI_Hafiza/sessions/` ve `00_MASTER_INDEX.md` güncellenir.

> **Not:** Bu aşamada yalnızca bu rapor (`AI_CENTRALIZATION_AUDIT.md`) oluşturulmuştur. Kuruluma geçmek için onayınızı bekliyorum.
